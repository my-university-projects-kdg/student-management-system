import {csrfToken} from "./csrf.js";
import {responseStatus} from "../lib.js";

export const handleRequest = async (data, url, method) => {
    return   await fetch(url, {
        method: method,
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json',
            ...csrfToken()
        },
        body: JSON.stringify(data)
    })
}

export const handleResponse = (response) => {


}
