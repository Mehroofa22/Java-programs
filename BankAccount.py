def positive_only(func):
    def wrapper(self, amount):
        if amount <= 0:
            print("Amount must be positive")
            return
        return func(self, amount)
    return wrapper


class BankAccount:
    def __init__(self, balance=0):
        self.balance = balance

    @positive_only
    def deposit(self, amount):
        self.balance += amount
        print("Balance:", self.balance)


acc = BankAccount(1000)
acc.deposit(500)
acc.deposit(-200)
