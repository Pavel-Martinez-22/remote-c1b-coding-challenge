import './Nav.scss';
import React, { Fragment } from 'react';
import {IRoute, routes} from '../../routes/routes';
import { Link } from 'react-router';

export default ({currentPage}) => {
    return (
        <nav className='Nav'>
            <div>
                <h1>VGK Games Tracker</h1>
            </div>
            {routes.map((route: IRoute, index) => {
                return route.path === currentPage ? (
                    <Fragment key={index}>
                        <span>{route.linkTitle}</span>&nbsp;{routes.length - 1 !== index && '|'}&nbsp;
                    </Fragment>
                ) : (
                    <Fragment key={index}>
                        <Link to={route.path}>{route.linkTitle}</Link>&nbsp;{routes.length - 1 !== index && '|'}&nbsp;
                    </Fragment>
                )
            })}
        </nav>
    )
}