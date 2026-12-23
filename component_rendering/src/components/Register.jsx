const Register = () => {

    function takeinput(e){
        console.log(e.target.value)

    }
  return (
    <>
    <div>Register</div>

    <input type="text" name="sometext" onChange={takeinput} />
    </>
  )
}

export default Register