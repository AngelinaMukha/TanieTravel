import {useState} from 'react'
import {Navigate, Route, Routes, useNavigate} from 'react-router'
import {useUsers} from './hooks/useUsers.js'
import Header from './components/layout/Header.jsx'
import HomePage from './pages/HomePage.jsx'
import OfferDetailsPage from './pages/OfferDetailsPage.jsx'
import AgentPage from './pages/AgentPage.jsx'
import AdminPage from './pages/AdminPage.jsx'
import TravelRequestsPage from './pages/TravelRequestsPage.jsx'
import TravelRequestDetailsPage from './pages/TravelRequestDetailsPage.jsx'

function App() {
    const {users, loading, error} = useUsers()
    const [selectedUserId, setSelectedUserId] = useState(null)
    const navigate = useNavigate()

    const selectedUser = users.find(user => user.id === selectedUserId) ?? null

    const isGuest = selectedUser === null
    const isCustomer = selectedUser?.role === 'CUSTOMER'
    const isAgent = selectedUser?.role === 'AGENT'
    const isAdmin = selectedUser?.role === 'ADMIN'
    const canSearch = isGuest || isCustomer || isAgent || isAdmin

    function handleUserChange(userId) {
        setSelectedUserId(userId)
        navigate('/')
    }

    return (<div className="app">
        <Header
            users={users}
            selectedUser={selectedUser}
            onUserChange={handleUserChange}
            loading={loading}
            error={error}
        />
        <Routes>
            <Route path="/"
                   element={isGuest || isCustomer ? <HomePage/> : isAgent ? <AgentPage user={selectedUser}/> : isAdmin ?
                       <AdminPage users={users}/> : <p>Nieznana rola.</p>}/>

            <Route path="/search" element={canSearch ? <HomePage/> : <Navigate to="/" replace/>}/>

            <Route path="/offers/:offerId" element={canSearch ? <OfferDetailsPage/> : <Navigate to="/" replace/>}/>

            <Route path="/my-requests" element={isCustomer ?
                <TravelRequestsPage key={selectedUser.id} user={selectedUser}/> : <Navigate to="/" replace/>}/>

            <Route path="/my-requests/:requestId" element={isCustomer ?
                <TravelRequestDetailsPage key={selectedUser.id} user={selectedUser}/> : <Navigate to="/" replace/>}/>

            <Route path="*" element={<Navigate to="/" replace/>}/>
        </Routes>
    </div>)
}

export default App