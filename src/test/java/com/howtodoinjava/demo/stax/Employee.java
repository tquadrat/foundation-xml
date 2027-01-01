/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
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

package com.howtodoinjava.demo.stax;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary The implementation for an employee's data set for the XML
 *  tests.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Employee.java 1369 2026-12-31 17:19:49Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: Employee.java 1369 2026-12-31 17:19:49Z tquadrat $" )
public class Employee implements Serializable
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The employee id.}</p>
     */
    @SuppressWarnings( "FieldNamingConvention" )
    private int m_Id;

    /**
     *  <p>{@summary The name.}</p>
     */
    private String m_Name;

    /**
     *  <p>{@summary The title.}</p>
     */
    private String m_Title;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class:
     *  {@value}.}</p>
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = 1L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    @SuppressWarnings( "RedundantNoArgConstructor" )
    public Employee()
    {
        //  TODO Implement the constructor!
    }   //  Employee()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( {"NonFinalFieldReferenceInEquals", "AccessingNonPublicFieldOfAnotherObject"} )
    @Override
    public final boolean equals( final Object obj )
    {
        var retValue = this == obj;
        if( !retValue && (obj instanceof final Employee other) )
        {
            retValue = m_Id == other.m_Id
                && m_Name.equals( other.m_Name )
                && m_Title.equals( other.m_Title );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  equals()

    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "NonFinalFieldReferencedInHashCode" )
    @Override
    public final int hashCode() { return Objects.hash( m_Id, m_Name, m_Title ); }

    /**
     *  <p>{@summary Sets the employee id.}</p>
     *
     *  @param  id  The id
     */
    public final void setId( final int id ) { m_Id = id; }

    /**
     *  <p>{@summary Sets the name of the employee.}</p>
     *
     *  @param  name    The name.
     */
    public final void setName( final String name ) { m_Name = name; }

    /**
     *  <p>{@summary Sets the employee's title.}</p>
     *
     *  @param  title   The title.
     */
    public final void setTitle( final String title ) { m_Title = title; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString()
    {
        return "Employee [m_Id=" + m_Id + ", m_Name=" + m_Name + ", m_Title=" + m_Title + "]";
    }   //  toString()
}
//  class Employee

/*
 *  End of File
 */