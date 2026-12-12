import { useEffect, useState } from 'react'

import {
    getDepartureCities,
    getDestinations,
} from '../api/catalogApi.js'

export function useCatalog() {
    const [departureCities, setDepartureCities] = useState([])
    const [destinations, setDestinations] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        async function loadCatalog() {
            try {
                setLoading(true)
                setError('')

                const [departureCitiesData, destinationsData]
                    = await Promise.all([getDepartureCities(), getDestinations()])

                setDepartureCities(departureCitiesData)
                setDestinations(destinationsData)

            } catch (error) {

                console.error(error)
                setError('Nie udało się załadować opcji wyszukiwania.')

            } finally {
                setLoading(false)
            }
        }
        loadCatalog()
    }, [])

    return {
        departureCities,
        destinations,
        loading,
        error
    }
}