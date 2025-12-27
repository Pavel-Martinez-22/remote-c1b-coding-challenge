import "./Games.scss";
import React, { Fragment, useEffect, useState } from "react";
import Nav from "../../Components/Nav/Nav";
import { fetchGamesList } from "../../services/GamesService";

export interface IGame {
  date: string;
  homeScore: number;
  awayScore: number;
  homeTeam: string;
  awayTeam: string;
  homeTeamLogo: string;
  awayTeamLogo: string;
}

export default ({ path }) => {
  let [games, setGames] = useState<Array<IGame>>([]);

  useEffect(() => {
    fetchGamesList().then(setGames).catch(console.error);
  }, []);

  return (
    <section className="Games">
      <Nav currentPage={path} />
      <table>
        <thead>
          <tr>
            <th>Date</th>
            <th>Home Team</th>
            <th>Away Team</th>
            <th>Result</th>
          </tr>
        </thead>
        <tbody>
          {games?.map((game: IGame, index) => (
            <tr key={index}>
              <td>{new Date(game.date).toLocaleString()}</td>
              <td>
                <div className="logo">
                  <img src={game.homeTeamLogo} alt={`${game.homeTeam} logo`} />
                </div>
                <div className="teamName">{game.homeTeam}</div>
              </td>
              <td>
                <div className="logo">
                  <img src={game.awayTeamLogo} alt={`${game.awayTeam} logo`} />
                </div>
                <div className="teamName">{game.awayTeam}</div>
              </td>
              <td>
                {game.homeScore}&nbsp;-&nbsp;{game.awayScore}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  );
};
