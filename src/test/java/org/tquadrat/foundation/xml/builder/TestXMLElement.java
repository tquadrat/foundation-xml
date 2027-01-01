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

import static java.util.Collections.emptySet;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.Objects.nonNull;
import static org.tquadrat.foundation.xml.builder.XMLElement.Flags.ALLOWS_TEXT;
import static org.tquadrat.foundation.xml.builder.XMLElement.NO_APPEND;

import java.net.URI;
import java.util.EnumSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.IllegalOperationException;
import org.tquadrat.foundation.xml.helper.XMLTestBase;

/**
 *  <p>{@summary Some tests for the methods in the interface
 *  {@link XMLElement}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestXMLElement.java 1371 2027-01-01 11:07:11Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestXMLElement.java 1371 2027-01-01 11:07:11Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.xml.builder.TestXMLElement" )
public class TestXMLElement extends XMLTestBase
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary A quite stupid implementation for the interface
     *  {@link XMLElement}
     *  only for test purposes.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: TestXMLElement.java 1371 2027-01-01 11:07:11Z tquadrat $
     */
    @SuppressWarnings( "ClassWithTooManyConstructors" )
    @ClassVersion( sourceVersion = "$Id: TestXMLElement.java 1371 2027-01-01 11:07:11Z tquadrat $" )
    private static final class SimpleXMLElement extends org.tquadrat.foundation.xml.builder.spi.XMLElementAdapter
    {
            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary Creates a new {@class} instance with the name
         *  &quot;{@code element}&quot;.}</p>
         */
        public SimpleXMLElement() { this( "element" ); }

        /**
         *  <p>{@summary {@constructor}}</p>
         *  <p>The given element name is validated using the method that is
         *  provided by
         *  {@link XMLBuilderUtils#getElementNameValidator()}.</p>
         *
         *  @param elementName The element name.
         */
        public SimpleXMLElement( final String elementName )
        {
            super( elementName );
        }   //  SimpleXMLElement()

        /**
         *  <p>{@summary Creates a new {@class} instance with the name
         *  &quot;{@code element}&quot;.}</p>
         *  <p>The given element name is validated using the method that is
         *  provided by
         *  {@link XMLBuilderUtils#getElementNameValidator()}.</p>
         *
         *  @param  validChildren   The list of the names for valid children;
         *      if {@null}, no children are allowed, if empty, children are
         *      allowed, but they will not be validated.
         *  @param  validAttributes The list of the valid attributes; if empty
         *      or {@null}, the attributes will not be validated.
         *  @param  attributeSequence   The sequence for the attributes; if
         *      empty or {@null}, the attributes will be sorted
         *      alphabetically.
         *  @param  allowText   {@true} if the element allows text,
         *      {@false} if not.
         *
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerAttributes(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerSequence(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.ChildSupport#registerChildren(String...)
         */
        public SimpleXMLElement( final String[] validChildren, final String[] validAttributes, final String[] attributeSequence, final boolean allowText )
        {
            this( "element", validChildren, validAttributes, attributeSequence, allowText );
        }   //  SimpleXMLElement()

        /**
         *  <p>{@summary {@constructor}}</p>
         *  <p>The given element name is validated using the method that is
         *  provided by
         *  {@link XMLBuilderUtils#getElementNameValidator()}.</p>
         *
         *  @param  elementName The element name.
         *  @param  validChildren   The list of the names for valid children;
         *      if {@null}, no children are allowed, if empty, children are
         *      allowed, but they will not be validated.
         *  @param  validAttributes The list of the valid attributes; if empty
         *      or {@null}, the attributes will not be validated.
         *  @param  attributeSequence   The sequence for the attributes; if
         *      empty or {@null}, the attributes will be sorted
         *      alphabetically.
         *  @param  allowText   {@true} if the element allows text,
         *      {@false} if not.
         *
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerAttributes(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerSequence(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.ChildSupport#registerChildren(String...)
         */
        public SimpleXMLElement( final String elementName, final String[] validChildren, final String[] validAttributes, final String[] attributeSequence, final boolean allowText )
        {
            super( elementName, allowText ? EnumSet.of( ALLOWS_TEXT ) : EnumSet.noneOf( Flags.class) );
            if( nonNull( validChildren ) ) registerValidChildren( validChildren );
            if( nonNull( validAttributes ) ) registerValidAttributes( validAttributes );
            if( nonNull( attributeSequence ) ) registerAttributeSequence( attributeSequence );
        }   //  SimpleXMLElement()

        /**
         *  <p>{@summary Creates a new {@class} instance with the name
         *  &quot;{@code element}&quot;.}</p>
         *  <p>The given element name is validated using the method that is
         *  provided by
         *  {@link XMLBuilderUtils#getElementNameValidator()}.</p>
         *
         *  @param  flags   The flags that are used to configure the new
         *      instance.
         *
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerAttributes(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerSequence(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.ChildSupport#registerChildren(String...)
         */
        public SimpleXMLElement( final Set<Flags> flags )
        {
            this( "element", flags );
        }   //  SimpleXMLElement()

        /**
         *  <p>{@summary {@constructor}}</p>
         *  <p>The given element name is validated using the method that is
         *  provided by
         *  {@link XMLBuilderUtils#getElementNameValidator()}.</p>
         *
         *  @param  elementName The element name.
         *  @param  flags   The flags that are used to configure the new
         *      instance.
         *
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerAttributes(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.AttributeSupport#registerSequence(String...)
         *  @see org.tquadrat.foundation.xml.builder.spi.ChildSupport#registerChildren(String...)
         */
        public SimpleXMLElement( final String elementName, final Set<Flags> flags )
        {
            super( elementName, flags );
        }   //  SimpleXMLElement()
    }
    //  class SimpleXMLElement

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Test for the method
     *  {@link XMLElement#setId(String)}.}</p>
     */
    @SuppressWarnings( "NewMethodNamingConvention" )
    @Test
    final void setIdFail()
    {
        skipThreadTest();

        final XMLElement candidate = new SimpleXMLElement();

        assertThrows( IllegalArgumentException.class, () -> candidate.setId( "1234" ) );
    }   //  setIdFail()

    /**
     *  <p>{@summary Tries to add something to an element that does not allow
     *  that something is added to it.}</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @Test
    final void testAddSomethingFail() throws Exception
    {
        skipThreadTest();

        /*
         * An element that does not allow children or attributes, not even
         * text.
         */
        final XMLElement candidate = new SimpleXMLElement( null, null, null, false );

        assertThrows( IllegalOperationException.class, () -> candidate.addCDATA( "CDATA" ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addChild( new SimpleXMLElement() ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addPredefinedMarkup( "<child />" ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addText( "text" ) );

        //---* Comments can be added always *----------------------------------
        assertDoesNotThrow( () -> candidate.addComment( "comment" ) );

        //---* Attributes are always allowed *---------------------------------
        assertDoesNotThrow( () -> candidate.setAttribute( "attribute", "value", NO_APPEND ) );

        //---* Namespaces are always allowed *---------------------------------
        assertDoesNotThrow( () -> candidate.setNamespace( new Namespace( URI.create( "tquadrat.org/foundation" ) ) ) );
        assertDoesNotThrow( () -> candidate.setNamespace( "prefix", "tquadrat.org/foundation" ) );
        assertDoesNotThrow( () -> candidate.setNamespace( "prefix", URI.create( "tquadrat.org/foundation" ) ) );
        assertDoesNotThrow( () ->  candidate.setNamespace( "tquadrat.org/foundation" ) );
        assertDoesNotThrow( () -> candidate.setNamespace( URI.create( "tquadrat.org/foundation" ) ) );
    }   //  testAddSomethingFail()

    /**
     *  <p>{@summary Tries to add something to an element that does not allow that something
     *  is added to it.}</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @Test
    final void testAddSomethingFailNew() throws Exception
    {
        skipThreadTest();

        /*
         * An element that does not allow children or attributes, not even
         * text.
         */
        final XMLElement candidate = new SimpleXMLElement( emptySet() );

        assertThrows( IllegalOperationException.class, () -> candidate.addCDATA( "CDATA" ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addChild( new SimpleXMLElement() ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addPredefinedMarkup( "<child />" ) );
        assertThrows( IllegalOperationException.class, () -> candidate.addText( "text" ) );

        //---* Comments can be added always *----------------------------------
        assertDoesNotThrow( () -> candidate.addComment( "comment" ) );

        //---* Attributes are always allowed *---------------------------------
        assertDoesNotThrow( () -> candidate.setAttribute( "attribute", "value", NO_APPEND ) );

        //---* Namespaces are always allowed *---------------------------------
        assertDoesNotThrow( () -> candidate.setNamespace( new Namespace( URI.create( "tquadrat.org/foundation" ) ) ) );
        assertDoesNotThrow( () -> candidate.setNamespace( "prefix", "tquadrat.org/foundation" ) );
        assertDoesNotThrow( () -> candidate.setNamespace( "prefix", URI.create( "tquadrat.org/foundation" ) ) );
        assertDoesNotThrow( () -> candidate.setNamespace( "tquadrat.org/foundation" ) );
        assertDoesNotThrow( () -> candidate.setNamespace( URI.create( "tquadrat.org/foundation" ) ) );
    }   //  testAddSomethingFailNew()
}
//  class TestXMLElement

/*
 *  End of File
 */