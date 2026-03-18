import API from "@/config/api";
import * as actionTypes from "./ActionTypes";

export const createComment = (commentData) => {
  return async (dispatch) => {
    dispatch({ type: actionTypes.CREATE_COMMENT_REQUEST });
    try {
      const response = await API.post("/api/comments", commentData);
      console.log("Comment created: ", response.data);
      dispatch({
        type: actionTypes.CREATE_COMMENT_SUCCESS,
        comment: response.data,
      });
    } catch (error) {
      console.log("error ", error);
      dispatch({
        type: actionTypes.CREATE_COMMENT_FAILURE,
        error: error.message,
      });
    }
  };
};

export const deleteComment = (commentId) => {
  return async (dispatch) => {
    dispatch({ type: actionTypes.DELETE_COMMENT_REQUEST });
    try {
      const response = await API.delete(`/api/comments/${commentId}`);

      dispatch({
        type: actionTypes.DELETE_COMMENT_SUCCESS,
        commentId,
      });
    } catch (error) {
      console.log("error ", error);
      dispatch({
        type: actionTypes.DELETE_COMMENT_FAILURE,
        error: error.message,
      });
    }
  };
};

export const fetchComment = (issueId) => {
  return async (dispatch) => {
    dispatch({ type: actionTypes.FETCH_COMMENT_REQUEST });
    try {
      const response = await API.get(`/api/comments/${issueId}`);

      dispatch({
        type: actionTypes.FETCH_COMMENT_SUCCESS,
        comments: response.data,
      });

      console.log("fetched comments ", response.data);
    } catch (error) {
      console.log("error ", error);
      dispatch({
        type: actionTypes.FETCH_COMMENT_FAILURE,
        error: error.message,
      });
    }
  };
};
