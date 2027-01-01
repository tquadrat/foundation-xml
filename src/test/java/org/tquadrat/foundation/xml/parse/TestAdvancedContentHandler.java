/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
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

package org.tquadrat.foundation.xml.parse;

import static java.lang.String.format;
import static java.util.stream.Collectors.joining;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.StringReader;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.xml.helper.PropertiesHandler;
import org.tquadrat.foundation.xml.helper.PropertiesReader;
import org.tquadrat.foundation.xml.helper.XMLTestBase;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 *  <p>{@summary Test class for
 *  {@link AdvancedContentHandler}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestAdvancedContentHandler.java 1369 2026-12-31 17:19:49Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestAdvancedContentHandler.java 1369 2026-12-31 17:19:49Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.parse.TestAdvancedContentHandler" )
public class TestAdvancedContentHandler extends XMLTestBase
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The number of properties: {@value}.}</p>
     */
    public static final int NUMBER_OF_PROPERTIES = 15;

        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The properties "Stream".}</p>
     */
    @SuppressWarnings( "StaticVariableMayNotBeInitialized" )
    private static String m_Properties;

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Performs the setup for all tests in the class.}</p>
     *
     *  @throws Exception   Something has gone wrong during the setup.
     */
    @BeforeAll
    static final void setUpAll() throws Exception
    {
        //---* Setup the test data *-------------------------------------------
        m_Properties = IntStream.range( 0, NUMBER_OF_PROPERTIES )
            .mapToObj( i -> format( "Key%1$d=Value%1$d\n", i + 1 ) )
            .collect( joining() );
    }   //  setUpAll()

    /**
     *  <p>{@summary This method mainly performs the test for the class
     *  {@link AdvancedContentHandler}
     *  as far as this is possible for an abstract class.}</p>
     *
     *  @throws SAXException    Something went wrong unexpectedly.
     */
    @Test
    final void testParse() throws SAXException
    {
        skipThreadTest();

        //---* Create the content handler *------------------------------------
        final var contentHandler = new PropertiesHandler();

        //---* Create the input source *---------------------------------------
        final var stringReader = new StringReader( m_Properties );
        final var inputSource = new InputSource( stringReader );

        //---* Create the PropertiesReader object *----------------------------
        assertThrows( NullArgumentException.class, () -> new PropertiesReader( null ) );

        final var xmlReader = assertDoesNotThrow( () -> new PropertiesReader( contentHandler ) );
        assertNotNull( xmlReader );

        //---* Parse *---------------------------------------------------------
        assertDoesNotThrow( () -> xmlReader.parse( inputSource ) );
    }   //  testParse()
}
//  class TestAdvancedContentHandler

/*
 *  End of File
 */