const apiHost = "http://localhost:3300";

export const fetchGamesList = async () => {
  const apiResp = await fetch(apiHost + "/games");
  return await apiResp.json();
};
