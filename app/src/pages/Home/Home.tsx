import './Home.scss';
import React from 'react';
import Nav from '../../Components/Nav/Nav';

export default ({path}) => {
    return (
        <div className='Home'>
            <Nav currentPage={path} />
            <h2>Welcome to the VGK Tracker</h2>
            <main>
                <p>Here you can track games played by the Vegas Golden Knights.</p>
                <p>Currently this site is a work in progress, but hopefully with your help it can become much nicer.</p>
            </main>
        </div>
    )
};