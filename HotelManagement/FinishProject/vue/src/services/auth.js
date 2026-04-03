// src/services/auth.js
export function getUser() {
    try {
        return JSON.parse(localStorage.getItem("user")) || null
    } catch (e) {
        console.error("Failed to parse user data", e)
        return null
    }
}

export function getUserId() {
    const user = getUser()
    return user?.id || null
}

export function isAuthenticated() {
    return !!getUser()
}