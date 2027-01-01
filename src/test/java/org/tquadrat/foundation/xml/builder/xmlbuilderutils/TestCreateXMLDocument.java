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
import static org.tquadrat.foundation.lang.CommonConstants.ASCII;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.CommonConstants.UTF8;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLDocument;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.createXMLElement;

import java.net.URI;
import java.net.URISyntaxException;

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
 *  @version $Id: TestCreateXMLDocument.java 1372 2027-01-01 11:07:29Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestCreateXMLDocument.java 1372 2027-01-01 11:07:29Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.xmlbuilderutils.TestCreateXMLDocument" )
public class TestCreateXMLDocument extends XMLTestBase
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLDocument(String)},
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement)},
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, URI)},
     *  and
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, String, URI)}.}</p>
     *
     *  @throws URISyntaxException  Something went unexpectedly wrong.
     */
    @Test
    final void testCreateXMLDocument() throws URISyntaxException
    {
        skipThreadTest();

        String actual, expected;
        XMLDocument candidate;

        final var elementName = "element";
        final var element = createXMLElement( elementName );
        final var dtdURI = new URI( "tquadrat.org/foundation" );
        final var dtd = "dtd";

        candidate = createXMLDocument();
        expected = """
                   <?xml version='1.0'
                         encoding='UTF-8'
                         standalone='yes'?>
                   
                   <root/>""";
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLDocument( elementName );
        expected = """
                   <?xml version='1.0'
                         encoding='UTF-8'
                         standalone='yes'?>

                   <%s/>""".formatted( elementName );
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLDocument( element );
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLDocument( element, ASCII, dtdURI );
        expected = """
            <?xml version='1.0'
                  encoding='%2$s'
                  standalone='no'?>

            <!DOCTYPE %1$s SYSTEM "%3$s">
            <%1$s/>""".formatted( elementName, ASCII.name(), dtdURI );
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );

        candidate = createXMLDocument( element, ASCII, dtd, dtdURI );
        expected = """
            <?xml version='1.0'
                  encoding='%2$s'
                  standalone='no'?>

            <!DOCTYPE %1$s PUBLIC "%3$s" "%4$s">
            <%1$s/>""".formatted( elementName, ASCII.name(), dtd, dtdURI );
        assertNotNull( candidate );
        actual = candidate.toString();
        assertEquals( expected, actual );
    }   //  testCreateXMLDocument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLDocument(String)}
     *  and
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, String, URI)}.}</p>
     */
    @Test
    final void testCreateXMLDocumentWithBlankArgument()
    {
        skipThreadTest();

        assertThrows( BlankArgumentException.class, () -> createXMLDocument( " " ) );

        final var element = createXMLElement( "element" );
        final var dtdURI = URI.create( "tquadrat.org/foundation" );
        assertThrows( BlankArgumentException.class, () -> createXMLDocument( element, UTF8, " ", dtdURI ) );
    }   //  testCreateXMLDocumentWithEmptyArgument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLDocument(String)}
     *  and
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, String, URI)}.}</p>
     */
    @Test
    final void testCreateXMLDocumentWithEmptyArgument()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> createXMLDocument( EMPTY_STRING ) );

        final var element = createXMLElement( "element" );
        final var dtdURI = URI.create( "tquadrat.org/foundation" );
        assertThrows( EmptyArgumentException.class, () -> createXMLDocument( element, UTF8, EMPTY_STRING, dtdURI ) );
    }   //  testCreateXMLDocumentWithEmptyArgument()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#createXMLDocument(String)},
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement)},
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, URI)},
     *  and
     *  {@link XMLBuilderUtils#createXMLDocument(XMLElement, java.nio.charset.Charset, String, URI)}.}</p>
     */
    @SuppressWarnings( "OverlyComplexMethod" )
    @Test
    final void testCreateXMLDocumentWithNullArgument()
    {
        skipThreadTest();

        final var element = createXMLElement( "element" );
        final var dtdURI = URI.create( "tquadrat.org/foundation" );

        assertThrows( NullArgumentException.class, () -> createXMLDocument( (String) null ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( (XMLElement) null ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( null, UTF8, dtdURI ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( element, null, dtdURI ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( element, UTF8, null ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( null, UTF8, "dtd", dtdURI ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( element, null, "dtd", dtdURI ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( element, UTF8, null, dtdURI ) );
        assertThrows( NullArgumentException.class, () -> createXMLDocument( element, UTF8, "dtd", null ) );
    }   //  testCreateXMLDocumentWithNullArgument()
}
//  class TestCreateXMLDocument

/*
 *  End of File
 */