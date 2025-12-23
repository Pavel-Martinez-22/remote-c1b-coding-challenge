import "./Games.scss";
import React, { Fragment, useEffect, useState } from "react";
import Nav from "../../Components/Nav/Nav";
import { fetchGamesList } from "../../services/GamesService";

export interface IGame {
  date: string;
  season: number;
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

  const [season, setSeason] = useState("2023");
  const [filteredSeason, setFilteredSeasons] = useState([]);

  const handleSeasonChange = (event: React.ChangeEvent<HTMLSelectElement>) => {
    const newSeason = event.target.value;
    setSeason(newSeason);
  };

  useEffect(() => {
    const filtered = games.filter((game) => {
      return game.season.toString() === season;
    });
    setFilteredSeasons(filtered);
  }, [games, season]);

  return (
    <section className="Games">
      <Nav currentPage={path} />
      <h2>Las Vegas Knights Schedule {season}</h2>
      <label htmlFor="season"> Select a Season:</label>
      <select id="season" onChange={handleSeasonChange}>
        <option value="2023">2023</option>
        <option value="2022">2022</option>
        <option value="2021">2021</option>
      </select>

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
          {filteredSeason?.map((game: IGame, index) => (
            <tr key={index}>
              <td>{new Date(game.date).toLocaleString()}</td>
              <td>
                <div className="logo">
                  <img src={game.homeTeamLogo} />
                </div>
                <div className="teamName">{game.homeTeam}</div>
              </td>
              <td>
                <div className="logo">
                  <img src={game.awayTeamLogo} />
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
