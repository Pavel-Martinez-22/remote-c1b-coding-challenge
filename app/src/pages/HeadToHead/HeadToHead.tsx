import "./HeadToHead.scss";
import React, { Fragment, useEffect, useState } from "react";
import Nav from "../../Components/Nav/Nav";
import { fetchGamesList } from "../../services/HeadToHeadService";
import { fetchTeamsList } from "../../services/HeadToHeadService";
import { fetchTeamsStatistics } from "../../services/HeadToHeadService";

export interface ITeamList {
  teamId: number;
  name: string;
  foundedYear: string;
  city: string;
}

export interface ITeamGame {
  name: string;
  logo: string;
}

export interface IScoreGame {
  home: number;
  away: number;
}

export interface IGame {
  date: string;
  homeTeam: ITeamGame;
  awayTeam: ITeamGame;
  score: IScoreGame;
}

export interface ITeamStats {
  name: string;
  logo: string;
}

export interface ICountryStats {
  name: string;
  flag: string;
}

export interface INumberStats {
  totalGames: number;
  winPercentage: string;
  lossPercentage: string;
  totalGoals: number;
}

export interface ITeamStatistics {
  team: ITeamStats;
  country: ICountryStats;
  statistics: INumberStats;
}

export default ({ path }) => {
  const [teams, setTeams] = useState<Array<ITeamList>>([]);
  let [games, setGames] = useState<Array<IGame>>([]);
  const [season, setSeason] = useState("2023");
  const [opponent, setOpponent] = useState("");
  const [searchInput, setSearchInput] = useState("");
  const [teamStats, setTeamStats] = useState<Array<ITeamStatistics>>([]);

  useEffect(() => {
    fetchTeamsList(season).then(setTeams).catch(console.error);
  }, [season]);

  useEffect(() => {
    if (!opponent) {
      return;
    }
    fetchGamesList(season, opponent).then(setGames).catch(console.error);
    fetchTeamsStatistics(season, opponent).then(setTeamStats).catch(console.error);
  }, [season, opponent]);

  const handleSeasonChange = (event: React.ChangeEvent<HTMLSelectElement>) => {
    const newSeason = event.target.value;
    setSeason(newSeason);
  };

  const handleSearchSubmit = (event) => {
    event.preventDefault();
    const search = searchInput.toLowerCase().trim();
    const vgkTeam = teams.find((team) => team.name === "Vegas Golden Knights");

    if (
      (vgkTeam && vgkTeam.name.toLowerCase().includes(search)) ||
      vgkTeam.city.toLowerCase().includes(search)
    ) {
      alert("Please select an opponent team other than Vegas Golden Knights.");
      return;
    }

    const matchedTeam = teams.find(
      (team) => team.name.toLowerCase().includes(search) || team.city.toLowerCase().includes(search)
    );

    if (!matchedTeam) {
      alert(`No matching team found for "${searchInput}"`);
      return;
    }

    setOpponent(String(matchedTeam.teamId));
  };

  return (
    <section className="head-to-head-page">
      <Nav currentPage={path} />
      <div className="head-to-head-content">
        <div className="card-container">
          {teamStats?.map((teamStat: ITeamStatistics, index) => (
            <div key={index} className="card">
              <div className="card-header">
                <img src={teamStat.team.logo} alt={teamStat.team.name} />
                <h2>{teamStat.team.name}</h2>
              </div>
              <div className="card-content">
                <img src={teamStat.country.flag} alt={teamStat.country.name} />
                <p>Country: {teamStat.country.name}</p>
                <p>Total Games: {teamStat.statistics.totalGames}</p>
                <p>Win Percentage: {teamStat.statistics.winPercentage}</p>
                <p>Loss Percentage: {teamStat.statistics.lossPercentage}</p>
                <p>Total Goals: {teamStat.statistics.totalGoals}</p>
              </div>
            </div>
          ))}
        </div>

        <div className="season-select">
          <label htmlFor="season"> Select a Season:</label>
          <select id="season" onChange={handleSeasonChange}>
            <option value="2023">2023</option>
            <option value="2022">2022</option>
            <option value="2021">2021</option>
          </select>
        </div>

        <form className="searchForm" onSubmit={handleSearchSubmit}>
          <label htmlFor="search">Search Opponent: </label>
          <input
            id="search"
            type="text"
            role="searchbox"
            placeholder="Search"
            value={searchInput}
            onChange={(event) => setSearchInput(event.target.value)}
          />
        </form>
        <section className="Games">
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
      </div>
    </section>
  );
};
