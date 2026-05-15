export interface SignupData {
  password: string;
  day: string;
  month: string;
  year: string;
  firstName: string;
  lastName: string;
  address: string;
  country: string;
  state: string;
  city: string;
  zipcode: string;
  mobile: string;
}

export const signupData: SignupData = {
  password: "Ahmed@123",
  day: "10",
  month: "5",
  year: "1995",
  firstName: "Adam",
  lastName: "Smith",
  address: "123 Test Street",
  country: "India",
  state: "Maharashtra",
  city: "Mumbai",
  zipcode: "400001",
  mobile: "9876543210",
};

export default signupData;
