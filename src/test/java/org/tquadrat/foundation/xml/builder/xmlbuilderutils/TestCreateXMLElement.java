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

package org.tquadrat.foundation.xml.builder.xmlbuilderutils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLDocument;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLElement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.xml.builder.XMLBuilderUtils;
import org.tquadrat.foundation.xml.builder.XMLDocument;
import org.tquadrat.foundation.xml.builder.XMLElement;
import org.tquadrat.foundation.xml.helper.XMLTestBase;

/**
 *  <p>{@summary Some tests for the class
 *  {@link XMLBuilderUtils}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestCreateXMLElement.java 1372 2027-01-01 11:07:29Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestCreateXMLElement.java 1372 2027-01-01 11:07:29Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.xmlbuilderutils.TestCreateXMLElement" )
public class TestCreateXMLElement extends XMLTestBase
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLElement(String)},
     *  {@link XMLBuilderUtils#createXMLElement(String, CharSequence)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement, CharSequence)}.
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument)},
     *  and
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument, CharSequence)}.}</p>
     */
    @Test
    final void testCreateXMLElement()
    {
        skipThreadTest();

        String actual, expected;
        XMLElement candidate;
        final XMLElement parent;
        parent = createXMLElement( "parent" );
        final var document = createXMLDocument();

        candidate = createXMLElement( "element" );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", parent );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", document );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", parent, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", document, EMPTY_STRING );
        expected = "\n<element/>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", "text" );
        expected = "\n<element>text</element>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", parent, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLElement( "element", document, "text" );
        expected = "\n<element>text</element>";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );
    }   //  testCreateXMLElement()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLElement(String)},
     *  {@link XMLBuilderUtils#createXMLElement(String, CharSequence)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement, CharSequence)}.
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument)},
     *  and
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument, CharSequence)}.}</p>
     */
    @Test
    final void testCreateXMLElementWithBlankElement()
    {
        skipThreadTest();

        final var document = createXMLDocument();

        assertThrows( BlankArgumentException.class, () -> createXMLElement( " " ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", " " ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", "text" ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", createXMLElement( "parent" ) ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", createXMLElement( "parent" ), " " ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", createXMLElement( "parent" ), "text" ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", document ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", document, " " ) );
        assertThrows( BlankArgumentException.class, () -> createXMLElement( " ", document, "text" ) );
    }   //  testCreateXMLElementWithBlankElement()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLElement(String)},
     *  {@link XMLBuilderUtils#createXMLElement(String, CharSequence)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement, CharSequence)}.
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument)},
     *  and
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument, CharSequence)}.}</p>
     */
    @Test
    final void testCreateXMLElementWithEmptyElement()
    {
        skipThreadTest();

        final var document = createXMLDocument();

        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, "text" ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, createXMLElement( "parent" ) ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, createXMLElement( "parent" ), EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, createXMLElement( "parent" ), "text" ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, document ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, document, EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> createXMLElement( EMPTY_STRING, document, "text" ) );
    }   //  testCreateXMLElementWithEmptyElement()

    /**
     *  Tests for
     *  {@link XMLBuilderUtils#createXMLElement(String)},
     *  {@link XMLBuilderUtils#createXMLElement(String, CharSequence)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement)},
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLElement, CharSequence)}.
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument)},
     *  and
     *  {@link XMLBuilderUtils#createXMLElement(String, XMLDocument, CharSequence)}.
     */
    @SuppressWarnings( {"OverlyLongMethod", "OverlyComplexMethod"} )
    @Test
    final void testCreateXMLElementWithNullArgument()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> createXMLElement( null ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, "text" ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (CharSequence) null ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLElement) null ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLDocument) null ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLElement( "parent" ) ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLDocument() ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLElement( "parent" ), EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLElement( "parent" ), "text" ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLDocument(), EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( null, createXMLDocument(), "text" ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLElement) null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLElement) null, "text" ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLDocument) null, EMPTY_STRING ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", (XMLDocument) null, "text" ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", createXMLElement( "parent" ), null ) );
        assertThrows( NullArgumentException.class, () -> createXMLElement( "element", createXMLDocument(), null ) );
    }   //  testCreateXMLElementWithNullArgument()
}
//  class TestCreateXMLElement

/*
 *  End of File
 */