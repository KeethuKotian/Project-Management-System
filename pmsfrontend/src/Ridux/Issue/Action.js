import * as actionTypes from "./ActionTypes"
import API from "@/config/api"

export const fetchIssues = (id) => {
  return async (dispatch) => {
    dispatch({ type: actionTypes.FETCH_ISSUES_REQUEST });
    try {
      const response = await API.get(`/api/issue/project/${id}`);
      console.log("fetch issues: ", response.data);
      dispatch({
        type: actionTypes.FETCH_ISSUES_SUCCESS,
        issues: response.data,
      });
    } catch (error) {
      console.log("error ", error);
      dispatch({
        type: actionTypes.FETCH_ISSUES_FAILURE,
        error: error.message,
      });
    }
  };
};


export const fetchIssueById = (id) => {
    return async (dispatch) => {
      dispatch({ type: actionTypes.FETCH_ISSUES_BY_ID_REQUEST});
      try {
        const response = await API.get(`/api/issue/${id}`);
        console.log("fetch issues by id: ", response.data);
        dispatch({
          type: actionTypes.FETCH_ISSUES_BY_ID_SUCCESS,
          issues: response.data,
        });
      } catch (error) {
        console.log("error ", error);
        dispatch({
          type: actionTypes.FETCH_ISSUES_BY_ID_FAILURE,
          error: error.message,
        });
      }
    };
  };

  export const updateIsuueStatus = ({id,status}) => {
    return async (dispatch) => {
      dispatch({ type: actionTypes.UPDATE_ISSUE_STATUS_REQUEST});
      try {
        const response = await API.put(`/api/issue/${id}/status/${status}`);
        console.log("update issue status: ", response.data);
        dispatch({
          type: actionTypes.UPDATE_ISSUE_STATUS_SUCCESS,
          issues: response.data,
        });
      } catch (error) {
        console.log("error ", error);
        dispatch({
          type: actionTypes.UPDATE_ISSUE_STATUS_FAILURE,
          error: error.message,
        });
      }
    };
  };


  export const assignIssueToUser = ({issueId,userId}) => {
    return async (dispatch) => {
      dispatch({ type: actionTypes.ASSIGNED_ISSUE_TO_USER_REQUEST});
      try {
        const response = await API.put(`/api/issue/${issueId}/assignee/${userId}`);
        console.log("assigned issue: ", response.data);
        dispatch({
          type: actionTypes.ASSIGNED_ISSUE_TO_USER_SUCCESS,
          issues: response.data,
        });
      } catch (error) {
        console.log("error ", error);
        dispatch({
          type: actionTypes.ASSIGNED_ISSUE_TO_USER_FAILURE,
          error: error.message,
        });
      }
    };
  };

  export const createIssue = (issueData) => {
    return async (dispatch) => {
      dispatch({ type: actionTypes.CREATE_ISSUE_REQUEST});
      try {
        const response = await API.post(`/api/issue`,issueData);
        
        dispatch({
          type: actionTypes.CREATE_ISSUE_SUCCESS,
          issue: response.data,
        });
        console.log('issue created successfully',response.data)
      } catch (error) {
       
        dispatch({
          type: actionTypes.CREATE_ISSUE_FAILURE,
          error: error.message,
        });
      }
    };
  };

  export const deleteIssue = (id) => {
    return async (dispatch) => {
      dispatch({ type: actionTypes.DELETE_ISSUE_REQUEST});
      try {
        await API.delete(`/api/issue/${id}`);
        
        dispatch({
          type: actionTypes.DELETE_ISSUE_SUCCESS,
          id,
        });
        console.log('issue deleted successfully',response.data)
      } catch (error) {
       
        dispatch({
          type: actionTypes.DELETE_ISSUE_FAILURE,
          error: error.message,
        });
      }
    };
  };

  