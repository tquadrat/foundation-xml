/*
 * ============================================================================
 *  Copyright © 2002-2027 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.xml.builder.internal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;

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
import org.tquadrat.foundation.xml.helper.XMLTestBase;

/**
 *  <p>{@summary Tests for the class
 *  {@link DocType}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestDocType.java 1076 2023-10-03 18:36:07Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestDocType.java 1076 2023-10-03 18:36:07Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.internal.TextDocType" )
public class TestDocType extends XMLTestBase
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Calls some methods from
     *  {@link DocType}
     *  to reach the coverage ratio.}</p>
     */
    @Test
    final void cover()
    {
        skipThreadTest();

        DocType candidate;
        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );

        candidate = new DocType( elementName, dtdName, uri );
        assertNotNull( candidate );

        assertTrue( candidate.getChildren().isEmpty() );
        assertTrue( candidate.getNamespaces().isEmpty() );
        assertFalse( candidate.hasChildren() );
        assertTrue( candidate.isBlock() );
        assertFalse( candidate.getAttribute( "attribute" ).isPresent() );
        assertTrue( candidate.getAttributes().isEmpty() );
    }   //  cover(()

    /**
     *  <p>{@summary Tests for the constructors
     *  {@link DocType#DocType(String, URI)}
     *  and
     *  {@link DocType#DocType(String, String, URI)}.}</p>
     */
    @Test
    final void testConstructor()
    {
        skipThreadTest();

        DocType candidate;
        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );

        candidate = new DocType( elementName, uri );
        assertNotNull( candidate );
        assertEquals( "DOCTYPE", candidate.getElementName() );

        candidate = new DocType( elementName, dtdName, uri );
        assertNotNull( candidate );
        assertEquals( "DOCTYPE", candidate.getElementName() );
    }   //  testConstructor()

    /**
     *  <p>{@summary Tests for the constructors
     *  {@link DocType#DocType(String, URI)}
     *  and
     *  {@link DocType#DocType(String, String, URI)}.}</p>
     */
    @Test
    final void testConstructorWithBlankArgument()
    {
        skipThreadTest();

        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );

        assertThrows( BlankArgumentException.class, () -> new DocType( " ", uri ) );
        assertThrows( BlankArgumentException.class, () -> new DocType( " ", dtdName, uri ) );
        assertThrows( BlankArgumentException.class, () -> new DocType( elementName, " ", uri ) );
    }   //  testConstructorWithBlankArgument()

    /**
     *  <p>{@summary Tests for the constructors
     *  {@link DocType#DocType(String, URI)}
     *  and
     *  {@link DocType#DocType(String, String, URI)}.}</p>
     */
    @Test
    final void testConstructorWithEmptyArgument()
    {
        skipThreadTest();

        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );

        assertThrows( EmptyArgumentException.class, () -> new DocType( EMPTY_STRING, uri ) );
        assertThrows( EmptyArgumentException.class, () -> new DocType( EMPTY_STRING, dtdName, uri ) );
        assertThrows( EmptyArgumentException.class, () -> new DocType( elementName, EMPTY_STRING, uri ) );
    }   //  testConstructorWithEmptyArgument()

    /**
     *  <p>{@summary Tests for the constructors
     *  {@link DocType#DocType(String, URI)}
     *  and
     *  {@link DocType#DocType(String, String, URI)}.}</p>
     *
     *  @param  elementName The element name for the doc type, used for the
     *      element name AND the dtd name.
     */
    @ParameterizedTest
    @ValueSource( strings =
    {
        "xml", "1", " ", "With a blank", "xmlElement", "?", "|"
    })
    final void testConstructorWithInvalidArgument( final String elementName )
    {
        skipThreadTest();

        final var uri = URI.create( "tquadrat.org/foundation" );

        final Class<? extends Throwable> expectedException = elementName.isBlank()
            ? BlankArgumentException.class
            : InvalidXMLNameException.class;
        assertThrows( expectedException, () -> new DocType( elementName, uri ) );
        assertThrows( expectedException, () -> new DocType( elementName, "dtd", uri ) );
    }   //  testConstructorWithInvalidArgument()

    /**
     *  Tests for the constructors
     *  {@link DocType#DocType(String,URI)}
     *  and
     *  {@link DocType#DocType(String,String,URI)}
     */
    @SuppressWarnings( "OverlyComplexMethod" )
    @Test
    final void testConstructorWithNullArgument()
    {
        skipThreadTest();

        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );

        assertThrows( NullArgumentException.class, () -> new DocType( null, uri ) );
        assertThrows( NullArgumentException.class, () -> new DocType( elementName, null ) );
        assertThrows( NullArgumentException.class, () -> new DocType( null, dtdName, uri ) );
        assertThrows( NullArgumentException.class, () -> new DocType( elementName, null, uri ) );
        assertThrows( NullArgumentException.class, () -> new DocType( elementName, dtdName, null ) );
    }   //  testConstructorWithNullArgument()

    /**
     *  Tests for the methods
     *  {@link DocType#toString(int, boolean)}
     *  and
     *  {@link DocType#toString()}.
     */
    @Test
    final void testToString()
    {
        skipThreadTest();

        DocType candidate;
        final var elementName = "root";
        final var dtdName = "dtd";
        final var uri = URI.create( "tquadrat.org/foundation" );
        String actual, expected;

        candidate = new DocType( elementName, uri );
        assertNotNull( candidate );
        expected = "\n<!DOCTYPE root SYSTEM \"tquadrat.org/foundation\">";
        actual = candidate.toString();
        assertEquals( expected, actual );
        expected = "<!DOCTYPE root SYSTEM \"tquadrat.org/foundation\">";
        actual = candidate.toString( 0, false );
        assertEquals( expected, actual );
        expected = "\n    <!DOCTYPE root SYSTEM \"tquadrat.org/foundation\">";
        actual = candidate.toString( 1, true );
        assertEquals( expected, actual );

        candidate = new DocType( elementName, dtdName, uri );
        assertNotNull( candidate );
        expected = "\n<!DOCTYPE root PUBLIC \"dtd\" \"tquadrat.org/foundation\">";
        actual = candidate.toString();
        assertEquals( expected, actual );
        expected = "<!DOCTYPE root PUBLIC \"dtd\" \"tquadrat.org/foundation\">";
        actual = candidate.toString( 0, false );
        assertEquals( expected, actual );
        expected = "\n    <!DOCTYPE root PUBLIC \"dtd\" \"tquadrat.org/foundation\">";
        actual = candidate.toString( 1, true );
        assertEquals( expected, actual );
    }   //  testToString()
}
//  class TestDocType

/*
 *  End of File
 */