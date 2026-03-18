import axios from "axios";

export const API_BASE_URL = process.env.REACT_APP_API_URL;

const API = axios.create({ baseURL: API_BASE_URL });

const jwt = localStorage.getItem("jwt");

API.defaults.headers.common["Authorization"] = `Bearer ${jwt}`;
API.defaults.headers.post["Content-Type"] = "application/json";

export default API;