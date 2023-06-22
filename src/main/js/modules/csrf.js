export function csrfToken() {
    const header = document.querySelector('meta[name="_csrf_header"]').content;
    const token = document.querySelector('meta[name="_csrf"]').content;
    console.log(header, token)
    return {[header]: token}
}
