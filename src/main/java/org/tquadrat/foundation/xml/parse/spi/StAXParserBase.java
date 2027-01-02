/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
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

package org.tquadrat.foundation.xml.parse.spi;

import static java.lang.String.format;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.nonNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.util.StringUtils.isNotEmptyOrBlank;

import javax.xml.stream.Location;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.annotation.MountPoint;
import org.tquadrat.foundation.xml.parse.LocationLocator;
import org.tquadrat.foundation.xml.parse.XMLParseEventHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/**
 *  <p>{@summary The abstract base class for StAX based XML parsers.}</p>
 *  <p>An implementation of this class will parse an XML stream to an object
 *  of type {@code T} that is either provided with the constructor
 *  {@link #StAXParserBase(Object)}
 *  or will be created by an instance of
 *  {@link XMLParseEventHandler}.</p>
 *  <p>The parse event handler can be provided either programmatically, as
 *  shown in
 *  {@link org.tquadrat.foundation.xml.parse.StAXParser},
 *  or as methods in an implementation of this class.</p>
 *
 *  @param  <T> The type of the target data structure.
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: StAXParserBase.java 1374 2027-01-02 08:42:05Z tquadrat $
 *  @since 0.0.5
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "AbstractClassWithoutAbstractMethods" )
@ClassVersion( sourceVersion = "$Id: StAXParserBase.java 1374 2027-01-02 08:42:05Z tquadrat $" )
@API( status = EXPERIMENTAL, since = "0.0.5" )
public abstract class StAXParserBase<T>
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The message for missing handlers: {@value}.}</p>
     */
    public static final String MSG_NoHandler = """
        No handler was registered for element "%s"\
        """;

    /**
     *  <p>{@summary The message for an unexpected tag: {@value}.}</p>
     */
    public static final String MSG_UnexpectedTag = """
        The element tag "%s" is unexpected here\
        """;

        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The document element tag.}</p>
     */
    @SuppressWarnings( "OptionalUsedAsFieldOrParameterType" )
    private Optional<String> m_DocumentTag = Optional.empty();

    /**
     *  <p>{@summary The event handlers.}</p>
     */
    private final Map<String,XMLParseEventHandler<?>> m_Handlers = new HashMap<>();

    /**
     *  <p>{@summary The target data structure.}</p>
     */
    private T m_Target;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    protected StAXParserBase()
    {
        m_Target = null;
    }   //  StAXParserBase()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  target  The target data structure.
     */
    protected StAXParserBase( final T target )
    {
        setTarget( target );
    }   //  StAXParserBase()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Processes the given
     *  {@linkplain XMLEventReader event reader}.}</p>
     *
     *  @param  eventReader The XML stream.
     *  @return The target data structure.
     *  @throws SAXException    Something went wrong.
     */
    @SuppressWarnings( "unchecked" )
    @API( status = EXPERIMENTAL, since = "0.0.7" )
    @MountPoint( shouldCallSuper = true )
    protected T parse( final XMLEventReader eventReader ) throws SAXException
    {
        final var documentTag = m_DocumentTag.orElseThrow( () -> new SAXException( "Undefined document", new IllegalStateException( "No document tag provided" ) ) );
        try
        {
            ScanLoop: while( eventReader.hasNext() )
            {
                String elementName;
                var xmlEvent = eventReader.nextEvent();
                if( xmlEvent.isStartDocument() )
                {
                    elementName = documentTag;
                    xmlEvent = eventReader.nextTag();
                }
                else if( xmlEvent.isEndDocument() )
                {
                    elementName = documentTag;
                    if( eventReader.hasNext() ) xmlEvent = eventReader.nextTag();
                }
                else continue ScanLoop;

                final var handler = isNotEmptyOrBlank( elementName ) ? (XMLParseEventHandler<T>) retrieveHandler( elementName ) : null;
                setTarget( handler.process( eventReader, xmlEvent, m_Target, this::retrieveHandler ) );
            }   //  ScanLoop:
        }
        catch( final XMLStreamException e )
        {
            final var message = "XML parse failed";
            if( nonNull( e.getLocation() ) )
            {
                throw new SAXParseException( message, new LocationLocator( e.getLocation() ), e );
            }
            throw new SAXException( message, e );
        }

        final var retValue = m_Target;

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  parse()

    /**
     *  <p>{@summary Registers an element handler.}</p>
     *
     *  @param  elementName The element name.
     *  @param  isDocument  {@true} if the element name is the document
     *      name.
     *  @param  handler The parse event handler.
     */
    protected final void registerElementHandler( final String elementName, final boolean isDocument, final XMLParseEventHandler<?> handler )
    {
        if( isDocument && m_DocumentTag.isPresent() ) throw new IllegalStateException( "Document Tag was already set: %s".formatted( m_DocumentTag.get() ) );
        m_Handlers.put( requireNotEmptyArgument( elementName, "elementName" ), requireNonNullArgument( handler, "handler" ) );
        if( isDocument ) m_DocumentTag = Optional.of( elementName );
    }   //  registerElementHandler()

    /**
     *  <p>{@summary Throws an
     *  {@link XMLStreamException}
     *  that indicates an unexpected tag at the given location.}</p>
     *
     *  @param  elementName The encountered tag.
     *  @param  location    The location.
     *  @throws XMLStreamException  Always.
     */
    @API( status = EXPERIMENTAL, since = "0.0.7" )
    protected static final void reportUnexpectedTag( final String elementName, final Location location ) throws XMLStreamException
    {
        throw new XMLStreamException( format( MSG_UnexpectedTag, requireNotEmptyArgument( elementName, "elementName" ) ), requireNonNullArgument( location, "location" ) );
    }   //  reportUnexpectedTag()

    /**
     *  <p>{@summary Retrieves the XML parse event handler for the given
     *  element name.}</p>
     *
     *  @param  elementName The name of the element to handle.
     *  @return The requested instance of
     *      {@link XMLParseEventHandler}.
     *  @throws XMLStreamException  There is no registered handler for the
     *      given element name.
     */
    private final XMLParseEventHandler<?> retrieveHandler( final String elementName ) throws XMLStreamException
    {
        final var retValue = m_Handlers.get( requireNotEmptyArgument( elementName, "elementName" ) );
        if( isNull( retValue ) )
        {
            throw new XMLStreamException( format( MSG_NoHandler, elementName ) );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  retrieveHandler()

    /**
     *  <p>{@summary Sets the target data structure.}</p>
     *
     *  @param  target  The target data structure.
     */
    private final void setTarget( final T target )
    {
        m_Target = requireNonNullArgument( target, "target" );
    }   //  setTarget()
}
//  class StAXParserBase

/*
 *  End of File
 */