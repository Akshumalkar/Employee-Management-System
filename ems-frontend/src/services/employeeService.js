import API from "../api/axios";

export const getEmployees = async () => {

    const response = await API.get(
        "/employees?page=0&size=100"
    );

    return response.data;
};