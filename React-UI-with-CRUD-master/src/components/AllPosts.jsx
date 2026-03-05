import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import DeleteIcon from "@mui/icons-material/Delete";
import EditIcon from "@mui/icons-material/Edit";
import SearchIcon from "@mui/icons-material/Search";
import {
  Box,
  Card,
  Grid,
  InputAdornment,
  TextField,
  Typography,
} from "@mui/material";

const Search = () => {
  const [query, setQuery] = useState("");
  const [post, setPost] = useState([]);
  const navigate = useNavigate();

  const handleEdit = (id) => {
    navigate("/edit", { state: { id } });
  };

  const handleDelete = async (id) => {
    await axios.delete(`http://localhost:8080/jobPost/${id}`);
    setPost((prev) => prev.filter((p) => p.postId !== id)); // better than reload
  };

  useEffect(() => {
    const fetchPosts = async () => {
      try {
        const url =
          query.length > 2
            ? `http://localhost:8080/jobPost/Keyword/${query}`
            : `http://localhost:8080/jobPosts`;
        const response = await axios.get(url);
        setPost(response.data);
      } catch (err) {
        console.error(err);
      }
    };
    fetchPosts();
  }, [query]);

  return (
    <Grid container spacing={2} sx={{ margin: "2%" }}>
      <Grid item xs={12}>
        <Box>
          <TextField
            InputProps={{
              startAdornment: (
                <InputAdornment position="start">
                  <SearchIcon />
                </InputAdornment>
              ),
            }}
            placeholder="Search..."
            sx={{ width: "75%", padding: "2% auto" }}
            fullWidth
            onChange={(e) => setQuery(e.target.value)}
          />
        </Box>
      </Grid>

      {post.map((p) => (
        <Grid key={p.postId} item xs={12} md={6} lg={4}>
          <Card
            sx={{
              padding: "3%",
              overflow: "hidden",
              width: "84%",
              backgroundColor: "#ADD8E6",
            }}
          >
            <Typography
              variant="h5"
              sx={{
                fontSize: "2rem",
                fontWeight: "600",
                fontFamily: "sans-serif",
              }}
            >
              {p.postProfile}
            </Typography>

            <Typography
              sx={{ color: "#585858", marginTop: "2%", fontFamily: "cursive" }}
              variant="body1"
            >
              Description: {p.postDesc}
            </Typography>

            <br />

            <Typography variant="h6" sx={{ fontFamily: "unset" }}>
              Experience: {p.reqExperience} years
            </Typography>

            <Typography
              sx={{ fontFamily: "serif", fontSize: "400" }}
              gutterBottom
              variant="body1"
            >
              Skills:
            </Typography>

            {p.postTechStack.map((s, i) => (
              <Typography variant="body2" gutterBottom key={i}>
                {s}.
              </Typography>
            ))}

            <DeleteIcon
              onClick={() => handleDelete(p.postId)}
              sx={{ cursor: "pointer", marginRight: 1 }}
            />
            <EditIcon
              onClick={() => handleEdit(p.postId)}
              sx={{ cursor: "pointer" }}
            />
          </Card>
        </Grid>
      ))}
    </Grid>
  );
};

export default Search;
