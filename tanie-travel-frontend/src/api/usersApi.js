import {getJson} from './http.js'

export function getUsers() {
    return getJson('/api/demo/users')
}