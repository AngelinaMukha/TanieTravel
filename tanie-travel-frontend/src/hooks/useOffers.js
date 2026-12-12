import {useEffect, useState} from 'react'

import {getHotOffers, getOffers} from '../api/offersApi.js'

export function useOffers() {
    const [offers, setOffers] = useState([])
    const [totalElements, setTotalElements] = useState(0)
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')
    const [filters, setFilters] = useState(null)

    const isHotOffers = filters === null

    function loadOffers(newFilters = {}) {
        setLoading(true)
        setError('')
        setFilters({...newFilters})
    }

    useEffect(() => {
        let ignore = false

        async function fetchOffers() {
            try {
                if (filters === null) {
                    const data = await getHotOffers()
                    if (ignore) { //prevents an outdated request from updating the React state
                        return
                    }

                    const hotOffers = data.map(({offer, ...priceAnalysis}) =>
                        ({...offer, priceAnalysis}))
                    setOffers(hotOffers)
                    setTotalElements(hotOffers.length)
                } else {
                    const data = await getOffers(filters)
                    if (ignore) {
                        return
                    }

                    setOffers(data.content ?? [])
                    setTotalElements(data.totalElements ?? 0)
                }
            } catch (error) {
                if (!ignore) {
                    console.error(error)
                    setError('Nie udało się załadować ofert')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchOffers()

        return () => {
            ignore = true
        }
    }, [filters])

    return {
        offers,
        totalElements,
        loading,
        error,
        isHotOffers,
        loadOffers,
    }
}