import { getJson } from './http.js'

export function getDepartureCities() {
    return getJson('/api/catalog/departure-cities')
}

export function getDestinations() {
    return getJson('/api/catalog/destinations')
}