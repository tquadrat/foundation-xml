/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.xml.builder;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLDocument;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLElement;

import java.net.URI;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.xml.builder.spi.InvalidXMLNameException;
import org.tquadrat.foundation.xml.builder.spi.XMLElementFactoryBase;
import org.tquadrat.foundation.xml.helper.XMLTestBase;

/**
 *  <p>{@summary Some tests for the interface
 *  {@link org.tquadrat.foundation.xml.builder.XMLElementFactory}
 *  and the class
 *  {@link XMLElementFactoryBase}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestXMLElementFactory.java 1372 2027-01-01 11:07:29Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestXMLElementFactory.java 1372 2027-01-01 11:07:29Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.TestXMLElementFactory" )
public class TestXMLElementFactory extends XMLTestBase
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary A basic implementation of
     *  {@link XMLElementFactory}
     *  for testing purposes; it uses only the default capabilities.}</p>
     */
    @SuppressWarnings( "PublicInnerClass" )
    public static final class SimpleXMLElementFactory extends XMLElementFactoryBase
    {
            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary Creates a new {@class} instance that does not use a
         *  namespace.}</p>
         */
        public SimpleXMLElementFactory() { super(); }

        /**
         *  <p>{@summary Creates a new {@class} instance that uses the given
         *  namespace.}</p>
         *
         *  @param  namespace   The namespace that is used by this XML element
         *      factory.
         */
        @SuppressWarnings( "UseOfConcreteClass" )
        public SimpleXMLElementFactory( final Namespace namespace ) { super( namespace ); }
    }
    //  class SimpleXMLElementFactory

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Creates an instance of
     *  {@link SimpleXMLElementFactory}.}</p>
     *
     *  @return The XML element factory.
     */
    @SuppressWarnings( "static-method" )
    private final XMLElementFactory createXMLElementFactory() { return new SimpleXMLElementFactory(); }

    /**
     *  <p>{@summary Creates an instance of
     *  {@link SimpleXMLElementFactory}
     *  that uses the given namespace.}</p>
     *
     *  @param  namespace   The namespace to use.
     *  @return The XML element factory.
     */
    @SuppressWarnings( {"static-method", "UseOfConcreteClass"} )
    private final XMLElementFactory createXMLElementFactory( final Namespace namespace ) { return new SimpleXMLElementFactory( namespace ); }

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactory#composeElementName(String)}.}</p>
     *
     *  @param  elementName The name of the new element.
     */
    @SuppressWarnings( "OverlyComplexMethod" )
    @ParameterizedTest
    @ValueSource( strings =
    {
        "xml", "1", " ", "With a blank", "xmlElement", "?", "|", " LeadingBlank", "Two:many:colons", ":", "with:prefix", "colonAtTheEnd:", ":colonAtTheBeginning"
    })
    final void testComposeElementNameWithInvalidArgument( final String elementName)
    {
        skipThreadTest();

        final var prefix = "prefix";
        final var uri = URI.create( "tquadrat.org/foundation" );

        final var pos = elementName.indexOf( ":" );
        final var posLast = elementName.lastIndexOf( ":" );
        final var validWithoutPrefix = pos > 0 && pos == posLast && !elementName.endsWith( ":" );

        final var candidate1 = createXMLElementFactory();
        if( !validWithoutPrefix )
        {
            if( elementName.isBlank() )
            {
                assertThrows( BlankArgumentException.class, () -> candidate1.composeElementName( elementName ) );
            }
            else
            {
                assertThrows( InvalidXMLNameException.class, () -> candidate1.composeElementName( elementName ) );
            }
        }

        var namespace = new Namespace( uri );
        final var candidate2 = createXMLElementFactory( namespace );
        if( !validWithoutPrefix )
        {
            if( elementName.isBlank() )
            {
                assertThrows( BlankArgumentException.class, () -> candidate2.composeElementName( elementName ) );
            }
            else
            {
                assertThrows( InvalidXMLNameException.class, () -> candidate2.composeElementName( elementName ) );
            }
        }

        namespace = new Namespace( prefix, uri );
        final var candidate3 = createXMLElementFactory( namespace );
        if( elementName.isBlank() )
        {
            assertThrows( BlankArgumentException.class, () -> candidate3.composeElementName( elementName ) );
        }
        else
        {
            assertThrows( InvalidXMLNameException.class, () -> candidate3.composeElementName( elementName ) );
        }
    }   //  testComposeElementNameWithInvalidArgument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactoryBase#XMLElementFactoryBase(Namespace)}.}</p>
     */
    @Test
    final void testConstructor()
    {
        skipThreadTest();

        assertDoesNotThrow( () -> new SimpleXMLElementFactory() );

        final var prefix = "prefix";
        final var uri = URI.create( "tquadrat.org/foundation" );
        final var namespace = new Namespace( prefix, uri );
        assertDoesNotThrow( () -> new SimpleXMLElementFactory( namespace ) );
    }   //  testConstructor()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactoryBase#XMLElementFactoryBase(Namespace)}.}</p>
     */
    @Test
    final void testConstructorWithNullArgument()
    {
        skipThreadTest();

        @SuppressWarnings( "unused" ) final XMLElementFactoryBase candidate;

        assertThrows( NullArgumentException.class, () -> new SimpleXMLElementFactory( null ) );
    }   //  testConstructorWithNullArgument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactory#createXMLElement(String)},
     *  {@link XMLElementFactory#createXMLElement(String, CharSequence)},
     *  {@link XMLElementFactory#createXMLElement(String, XMLElement)},
     *  {@link XMLElementFactory#createXMLElement(String, XMLElement, CharSequence)}.
     *  {@link XMLElementFactory#createXMLElement(String, XMLDocument)},
     *  and
     *  {@link XMLElementFactory#createXMLElement(String, XMLDocument, CharSequence)}.}</p>
     */
    @SuppressWarnings( "OverlyLongMethod" )
    @Test
    final void testCreateXMLElement()
    {
        skipThreadTest();

        XMLElementFactory candidate;
        String actual;
        String expected;
        final String prefix;
        Namespace namespace;

        XMLElement element;
        final XMLElement parent;
        parent = createXMLElement( "parent" );
        final var document = createXMLDocument();
        final var uri = URI.create( "tquadrat.org/foundation" );

        //---------------------------------------------------------------------
        candidate = createXMLElementFactory();

        element = candidate.createXMLElement( "element" );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        //---------------------------------------------------------------------
        namespace = new Namespace( uri );
        candidate = createXMLElementFactory( namespace );

        element = candidate.createXMLElement( "element" );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        //---------------------------------------------------------------------
        prefix = "prefix";
        namespace = new Namespace( prefix, uri );
        candidate = createXMLElementFactory( namespace );

        element = candidate.createXMLElement( "element" );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", EMPTY_STRING );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, EMPTY_STRING );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, EMPTY_STRING );
        expected = "\n<prefix:element/>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", "text" );
        expected = "\n<prefix:element>text</prefix:element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", parent, "text" );
        expected = "\n<prefix:element>text</prefix:element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );

        element = candidate.createXMLElement( "element", document, "text" );
        expected = "\n<prefix:element>text</prefix:element>";
        assertNotNull( element );
        actual = element.toString();
        assertEquals( expected, actual );
    }   //  testCreateXMLElement()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactory#createXMLElement(String)},
     *  {@link XMLElementFactory#createXMLElement(String,CharSequence)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement,CharSequence)}.
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument)},
     *  and
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument,CharSequence)}.}</p>
     */
    @Test
    final void testCreateXMLElementWithBlankArgument()
    {
        skipThreadTest();

        final var prefix = "prefix";
        final var uri = URI.create( "tquadrat.org/foundation" );
        final var namespace = new Namespace( prefix, uri );
        final var candidate = createXMLElementFactory( namespace );

        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " " ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", "text" ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLElement( "parent" ) ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLElement( "parent" ), EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLElement( "parent" ), "text" ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLDocument() ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLDocument(), EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> candidate.createXMLElement( " ", createXMLDocument(), "text" ) );
    }   //  testCreateXMLElementWithBlankArgument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLElementFactory#createXMLElement(String)},
     *  {@link XMLElementFactory#createXMLElement(String,CharSequence)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement,CharSequence)}.
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument)},
     *  and
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument,CharSequence)}.}</p>
     */
    @Test
    final void testCreateXMLElementWithEmptyArgument()
    {
        skipThreadTest();

        final var prefix = "prefix";
        final var uri = URI.create( "tquadrat.org/foundation" );
        final var namespace = new Namespace( prefix, uri );
        final var candidate = createXMLElementFactory( namespace );

        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, "text" ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLElement( "parent" ) ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLElement( "parent" ), EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLElement( "parent" ), "text" ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLDocument() ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLDocument(), EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> candidate.createXMLElement( EMPTY_STRING, createXMLDocument(), "text" ) );
    }   //  testCreateXMLElementWithEmptyArgument()

    /**
     *  Tests for
     *  {@link XMLElementFactory#createXMLElement(String)},
     *  {@link XMLElementFactory#createXMLElement(String,CharSequence)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement)},
     *  {@link XMLElementFactory#createXMLElement(String,XMLElement, CharSequence)}.
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument)},
     *  and
     *  {@link XMLElementFactory#createXMLElement(String,XMLDocument,CharSequence)}.
     */
    @Test
    final void testCreateXMLElementWithNullArgument()
    {
        skipThreadTest();

        final var prefix = "prefix";
        final var uri = URI.create( "tquadrat.org/foundation" );
        final var namespace = new Namespace( prefix, uri );
        final var candidate = createXMLElementFactory( namespace );

        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, "text" ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (CharSequence) null ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLElement) null ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLDocument) null ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLElement( "parent" ) ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLDocument() ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLElement( "parent" ), EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLElement( "parent" ), "text" ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLDocument(), EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( null, createXMLDocument(), "text" ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLElement) null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLElement) null, "text" ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLDocument) null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", (XMLDocument) null, "text" ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", createXMLElement( "parent" ), null ) );
        assertThrows( NullArgumentException.class, () -> candidate.createXMLElement( "element", createXMLDocument(), null ) );
    }   //  testCreateXMLElementWithNullArgument()
}
//  class TestXMLElementFactory

/*
 *  End of File
 */