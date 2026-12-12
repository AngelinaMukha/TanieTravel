import {useEffect, useState} from 'react'
import {getUsers} from '../api/usersApi.js'

export function useUsers() {
    const [users, setUsers] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        let ignore = false

        async function fetchUsers() {
            try {
                const data = await getUsers()
                if (!ignore) {
                    setUsers(data)
                }
            } catch (error) {
                if (!ignore) {
                    setError('Nie udało się załadować użytkowników.')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchUsers()

        return () => {
            ignore = true
        }
    }, [])

    return {users, loading, error}
}