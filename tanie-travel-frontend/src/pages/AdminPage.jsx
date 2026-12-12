import '../styles/dashboard.css'

const ROLE_LABELS = {
    CUSTOMER: 'Klient',
    AGENT: 'Agent',
    ADMIN: 'Administrator'
}

function AdminPage({users}) {
    return (
        <main className="dashboard">
            <h1>Panel administratora</h1>
            <p>Lista użytkowników i przypisanych ról.</p>
            <div className="dashboard-table-wrapper">
                <table className="dashboard-table">
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Imię</th>
                        <th>Nazwisko</th>
                        <th>Email</th>
                        <th>Rola</th>

                    </tr>
                    </thead>
                    <tbody>

                    {users.map(user => (
                        <tr key={user.id}>
                            <td>{user.id}</td>
                            <td>{user.firstName}</td>
                            <td>{user.lastName}</td>
                            <td>{user.email}</td>
                            <td>
                                    <span className={`user-role user-role--${user.role.toLowerCase()}`}>
                                        {ROLE_LABELS[user.role]}
                                    </span>
                            </td>
                        </tr>
                    ))}

                    </tbody>
                </table>
            </div>
        </main>
    )
}

export default AdminPage