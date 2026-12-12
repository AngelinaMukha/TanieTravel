import {useEffect, useState} from 'react'
import {getOfferDetails} from '../api/offersApi.js'

export function useOfferDetails(offerId) {
    const [details, setDetails] = useState(null)
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        let ignore = false

        async function fetchDetails() {

            setLoading(true)
            setError('')
            setDetails(null)

            try {
                const data = await getOfferDetails(offerId)
                if (!ignore) {
                    setDetails(data)
                }
            } catch (error) {
                if (!ignore) {
                    setError('Nie udało się załadować szczegółów oferty.')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchDetails()

        return () => {
            ignore = true
        }
    }, [offerId])

    return {details, loading, error}

}