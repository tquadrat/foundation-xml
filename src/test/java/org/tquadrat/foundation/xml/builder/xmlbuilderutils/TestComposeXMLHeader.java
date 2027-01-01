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
import static org.tquadrat.foundation.lang.CommonConstants.UTF8;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.composeXMLHeader;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.xml.builder.XMLBuilderUtils;
import org.tquadrat.foundation.xml.helper.XMLTestBase;

/**
 *  <p>{@summary Some tests for the class
 *  {@link XMLBuilderUtils}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestComposeXMLHeader.java 1372 2027-01-01 11:07:29Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestComposeXMLHeader.java 1372 2027-01-01 11:07:29Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.xmlbuilderutils.TestComposeXMLHeader" )
public class TestComposeXMLHeader extends XMLTestBase
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#composeXMLHeader(java.nio.charset.Charset, boolean)}.}</p>
     */
    @Test
    final void testComposeXMLHeader()
    {
        skipThreadTest();

        final var candidate = composeXMLHeader( UTF8, true );
        final var expected = """
                   <?xml version='1.0'
                         encoding='UTF-8'
                         standalone='yes'?>
                   """;
        assertNotNull( candidate );
        final var actual = candidate.toString();
        assertEquals( expected, actual );
    }   //  testComposeXMLHeader()

    /**
     *  <p>{@summary Tests for
     *  {@link XMLBuilderUtils#composeXMLHeader(java.nio.charset.Charset,boolean)}.}</p>
     */
    @Test
    final void testComposeXMLHeaderWithNullArgument()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> composeXMLHeader( null, true ) );
        assertThrows( NullArgumentException.class, () -> composeXMLHeader( null, false ) );
    }   //  testComposeXMLHeaderWithNullArgument()
}
//  class TestComposeXMLHeader

/*
 *  End of File
 */