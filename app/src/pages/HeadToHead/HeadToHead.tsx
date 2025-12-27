import "./HeadToHead.scss";
import React, { Fragment, useEffect, useState } from "react";
import Nav from "../../Components/Nav/Nav";
import { fetchGamesList } from "../../services/HeadToHeadService";
import { fetchTeamsList } from "../../services/HeadToHeadService";

export interface ITeamList {
  teamId: number;
  name: string;
  foundedYear: string;
  city: string;
}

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
  const [teams, setTeams] = useState<Array<ITeamList>>([]);
  let [games, setGames] = useState<Array<IGame>>([]);
  const [season, setSeason] = useState("2023");
  const [opponent, setOpponent] = useState("");
  const [searchInput, setSearchInput] = useState("");

  useEffect(() => {
    fetchTeamsList(season).then(setTeams).catch(console.error);
  }, [season]);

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

  const handleSearchSubmit = (event) => {
    event.preventDefault();
    const search = searchInput.toLowerCase().trim();
    const vgkTeam = teams.find((team) => team.name === "Vegas Golden Knights");

    if (
      (vgkTeam && vgkTeam.name.toLowerCase().includes(search)) ||
      vgkTeam.city.toLowerCase().includes(search)
    ) {
      alert("Please select an opponent team other than Las Vegas Knights.");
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
    <section className="Games">
      <Nav currentPage={path} />

      <label htmlFor="season"> Select a Season:</label>
      <select id="season" onChange={handleSeasonChange}>
        <option value="2023">2023</option>
        <option value="2022">2022</option>
        <option value="2021">2021</option>
      </select>

      <form className="searchForm" onSubmit={handleSearchSubmit}>
        <label htmlFor="search">Search Opponent</label>
        <input
          id="search"
          type="text"
          role="searchbox"
          placeholder="Search Opponent"
          value={searchInput}
          onChange={(event) => setSearchInput(event.target.value)}
        />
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
