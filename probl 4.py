size = int(input("Enter the number: "))

match size:
  case 29:
    print("SMALL")
  case 30:
     print("MEDIUM")
  case 38:
     print("LARGE")
  case 42:
     print("XLARGE")
  case _:
     print("INVALID")
            
          
