const apiHost = "http://localhost:3300";
export const fetchGamesList = async (season: string, opponent: string) => {
  const apiResp = await fetch(`${apiHost}/games/headtohead?season=${season}&opponent=${opponent}`);
  return await apiResp.json();
};

export const fetchTeamsList = async (season: string) => {
  const apiResp = await fetch(`${apiHost}/teams?season=${season}`);
  return await apiResp.json();
};

export const fetchTeamsStatistics = async (season: string, opponent: string) => {
  const apiResp = await fetch(`${apiHost}/teams/statistics?season=${season}&opponent=${opponent}`);
  return await apiResp.json();
};
