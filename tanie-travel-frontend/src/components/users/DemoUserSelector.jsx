const ROLE_LABELS = {
    CUSTOMER: 'Klient',
    AGENT: 'Agent',
    ADMIN: 'Administrator'
}

function DemoUserSelector({users, selectedUser, onUserChange, loading, error}) {
    function handleChange(event) {
        const value = event.target.value
        onUserChange(value === '' ? null : Number(value))
    }

    return (
        <div className="demo-user-selector">
            <label htmlFor="demo-user">Just Demonstration mode</label>
            <select id="demo-user" value={selectedUser?.id ?? ''} onChange={handleChange} disabled={loading}>
                <option value="">Guest(not logged in)</option>
                {users.map(user => (
                    <option key={user.id} value={user.id}>
                        {user.firstName} {user.lastName} — {ROLE_LABELS[user.role]}
                    </option>
                ))}
            </select>
            {error && <small className="demo-user-error">{error}</small>}
        </div>
    )
}

export default DemoUserSelector