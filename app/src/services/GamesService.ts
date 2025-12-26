const apiHost = "http://localhost:3300";

export const fetchGamesList = async (season: string) => {
  const apiResp = await fetch(`${apiHost}/games?season=${season}`);
  return await apiResp.json();
};
