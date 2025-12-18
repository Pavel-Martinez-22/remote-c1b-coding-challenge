// import './App.css';
import React from 'react';
import {Route, BrowserRouter as Router, Routes} from 'react-router';
import {IRoute, routes} from './routes/routes';

export const App = () => {
    return (
         <div id='app-root'>
            <Router>
                <Routes>
                    {routes.map((route: IRoute, index) => (
                        <Route key={index} path={route.path} element={route.element} />
                    ))}
                </Routes>
            </Router>
        </div>
    )
}