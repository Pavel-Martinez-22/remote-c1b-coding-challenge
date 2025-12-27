import "./HeadToHead.scss";
import React, { Fragment, useEffect, useState } from "react";
import Nav from "../../Components/Nav/Nav";
import { fetchGamesList } from "../../services/HeadToHeadService";

export interface ITeam {
  name: string;
  logo: string;
}

export interface IScore {
  home: number;
  away: number;
}

export interface IGame {
  date: string;
  homeTeam: ITeam;
  awayTeam: ITeam;
  score: IScore;
}

export default ({ path }) => {
  let [games, setGames] = useState<Array<IGame>>([]);
  const [season, setSeason] = useState("2023");
  const [opponent, setOpponent] = useState("");

  useEffect(() => {
    if (!opponent) {
      return;
    }
    fetchGamesList(season, opponent).then(setGames).catch(console.error);
  }, [season, opponent]);

  const handleSeasonChange = (event: React.ChangeEvent<HTMLSelectElement>) => {
    const newSeason = event.target.value;
    setSeason(newSeason);
  };

  const handleSearchSubmit = (event: React.ChangeEvent<HTMLInputElement>) => {
    event.preventDefault();
    console.log("User pressed Enter. Searching for opponent:", opponent);
    /* const newOpponent = event.target.value;
    setOpponent(newOpponent); */
  };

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

      <form className="searchForm" onSubmit={handleSearchSubmit}>
        <label htmlFor="search">Search Opponent</label>
        <input id="search" type="text" role="searchbox" placeholder="Search Opponent" />
      </form>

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
                  <img src={game.homeTeam.logo} alt={game.homeTeam.name} />
                </div>
                <div className="teamName">{game.homeTeam.name}</div>
              </td>
              <td>
                <div className="logo">
                  <img src={game.awayTeam.logo} alt={game.awayTeam.name} />
                </div>
                <div className="teamName">{game.awayTeam.name}</div>
              </td>
              <td>
                {game.score.home}&nbsp;-&nbsp;{game.score.away}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  );
};
