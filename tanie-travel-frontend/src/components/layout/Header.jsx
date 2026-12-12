import '../../styles/header.css'
import {NavLink} from 'react-router'
import {LayoutDashboard, Search, ShieldCheck, ClipboardList} from 'lucide-react'
import DemoUserSelector from '../users/DemoUserSelector.jsx'

function Header({users, selectedUser, onUserChange, loading, error}) {
    return (
        <header className="site-header">
            <div className="site-header__inner">
                <a className="brand" href="/">
                    <div className="brand__logo">
                        T
                    </div>
                    <span className="brand__name">
                        TanieTravel
                    </span>
                </a>

                <nav className="site-nav">
                    {(!selectedUser || selectedUser.role === 'CUSTOMER') && (
                        <NavLink to="/" end>
                            <Search size={17}/>
                            Szukaj ofert
                        </NavLink>
                    )}
                    {selectedUser?.role === 'AGENT' && (
                        <>
                            <NavLink to="/" end>
                                <LayoutDashboard size={17}/>
                                Panel agenta
                            </NavLink>
                            <NavLink to="/search">
                                <Search size={17}/>
                                Szukaj ofert
                            </NavLink>
                        </>
                    )}
                    {selectedUser?.role === 'ADMIN' && (
                        <>
                            <NavLink to="/" end>
                                <ShieldCheck size={17}/>
                                Panel administratora
                            </NavLink>
                            <NavLink to="/search">
                                <Search size={17}/>
                                Szukaj ofert
                            </NavLink>
                        </>
                    )}

                    {selectedUser?.role === 'CUSTOMER' && (
                        <NavLink to="/my-requests">
                            <ClipboardList size={18}/>
                            Moje zapytania
                        </NavLink>
                    )}
                </nav>

                <DemoUserSelector users={users} selectedUser={selectedUser} onUserChange={onUserChange}
                                  loading={loading} error={error}/>

            </div>
        </header>
    )
}

export default Header