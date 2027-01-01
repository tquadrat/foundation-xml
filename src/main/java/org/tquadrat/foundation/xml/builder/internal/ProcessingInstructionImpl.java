/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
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

import static java.util.Collections.emptyList;
import static java.util.Collections.emptySet;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.tquadrat.foundation.lang.CommonConstants.CR;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;
import static org.tquadrat.foundation.util.StringUtils.isNotEmpty;
import static org.tquadrat.foundation.xml.builder.XMLBuilderUtils.getElementNameValidator;
import static org.tquadrat.foundation.xml.builder.spi.SGMLPrinter.repeat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.util.LazyList;
import org.tquadrat.foundation.xml.builder.Namespace;
import org.tquadrat.foundation.xml.builder.ProcessingInstruction;
import org.tquadrat.foundation.xml.builder.spi.AttributeSupport;
import org.tquadrat.foundation.xml.builder.spi.Element;
import org.tquadrat.foundation.xml.builder.spi.InvalidXMLNameException;

/**
 *  <p>{@summary The implementation for the interface
 *  {@link ProcessingInstruction}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: ProcessingInstructionImpl.java 1373 2027-01-01 13:01:07Z tquadrat $
 *  @since 0.0.5
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: ProcessingInstructionImpl.java 1373 2027-01-01 13:01:07Z tquadrat $" )
@API( status = INTERNAL, since = "0.0.5" )
public final class ProcessingInstructionImpl implements ProcessingInstruction
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The attributes for the processing instruction.}</p>
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    private final AttributeSupport m_Attributes;

    /**
     *  <p>{@summary The data for the processing instruction.}</p>
     */
    private final LazyList<String> m_Data = LazyList.use( false, ArrayList::new );

    /**
     *  <p>{@summary The name for this processing instruction.}</p>
     */
    private final String m_ElementName;

    /**
     *  <p>{@summary The parent for this processing instruction.}</p>
     */
    private Element m_Parent = null;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  name    The name for this processing instruction.
     */
    public ProcessingInstructionImpl( final String name ) { this( name, null ); }

    /**
     *  <p>{@summary Creates the {@class} instance for the XML header.}</p>
     */
    @SuppressWarnings( "ThisEscapedInObjectConstruction" )
    public ProcessingInstructionImpl()
    {
        m_ElementName = "xml";

        final var attributeSequence = new String [] {"version", "encoding", "standalone"};

        m_Attributes = new AttributeSupport( this, true );
        m_Attributes.registerAttributes( attributeSequence );
        m_Attributes.registerSequence( attributeSequence );
    }   //  ProcessingInstruction()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  name    The name for this processing instruction.
     *  @param  data    The data for the processing instruction; can be
     *      {@null}.
     */
    @SuppressWarnings( "ThisEscapedInObjectConstruction" )
    public ProcessingInstructionImpl( final String name, final CharSequence data )
    {
        if( !getElementNameValidator().test( requireNotBlankArgument( name, "name" ) ) )
        {
            throw new InvalidXMLNameException( name );
        }
        m_ElementName = name;
        if( isNotEmpty( data  ) ) m_Data.add( data.toString() );

        m_Attributes = new AttributeSupport( this, false );
    }   //  ProcessingInstruction()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final ProcessingInstruction addData( final CharSequence data )
    {
        m_Data.add( requireNotBlankArgument( data, "data" ).toString() );

        //---* Done *----------------------------------------------------------
        return this;
    }   //  addData()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Optional<String> getAttribute( final String name ) { return m_Attributes.getAttribute( name ); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Map<String,String> getAttributes() { return m_Attributes.getAttributes(); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Collection<? extends Element> getChildren() { return emptyList(); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String getElementName() { return m_ElementName; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Collection<Namespace> getNamespaces() { return emptySet(); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Optional<Element> getParent() { return Optional.ofNullable( m_Parent ); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean hasChildren() { return false; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean isBlock() { return true; }

    /**
     *  <p>{@inheritDoc}</p>
     *  <p>The given attribute name is validated using the method that is
     *  provided by
     *  {@link org.tquadrat.foundation.xml.builder.XMLBuilderUtils#getAttributeNameValidator()}.</p>
     */
    @Override
    public final ProcessingInstruction setAttribute( final String name, final CharSequence value, final Optional<? extends CharSequence> append ) throws IllegalArgumentException
    {
        m_Attributes.setAttribute( name, value, append );

        //---* Done *----------------------------------------------------------
        return this;
    }   //  setAttribute()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final <E extends Element> void setParent( final E parent ) { m_Parent = requireNonNullArgument( parent, "parent" ); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString( final int indentationLevel, final boolean prettyPrint )
    {
        final var text = new StringBuilder( 256 );

        //---* Determine the filler *------------------------------------------
        final var filler = prettyPrint ? "\n" + repeat( indentationLevel, m_ElementName.length() + 2 ) : EMPTY_STRING;

        //---* Add the data *--------------------------------------------------
        if( m_Data.isPresent() )
        {
            final var joiner = new StringJoiner( filler + " ", " ", EMPTY_STRING );
            for( final var data : m_Data ) joiner.add( data );
            text.append( joiner );
        }

        //---* Add the attributes *--------------------------------------------
        getAttributes().forEach( (key,value) ->
        {
            if( !text.isEmpty() ) text.append( filler );
            text.append( ' ' )
                .append( key )
                .append( "='")
                .append( value )
                .append( '\'' );
        } );

        //---* Calculate the indentation *-------------------------------------
        final var indentation = prettyPrint && (indentationLevel > 0) ? repeat( indentationLevel ) : EMPTY_STRING;
        final var newLine = prettyPrint ? CR : EMPTY_STRING;

        //---* Render the element *--------------------------------------------
        final var retValue = "%3$s<?%1$s%2$s?>%4$s".formatted( m_ElementName, text, indentation, newLine );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString() { return toString( 0, true ); }
}
//  class ProcessingInstruction

/*
 *  End of File
 */