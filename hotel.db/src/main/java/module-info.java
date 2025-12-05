module hotel.db {
  requires hotel.core;
  exports com.bnadem.hotel.db.api;
  provides com.bnadem.hotel.db.api.DataProvider with com.bnadem.hotel.db.memory.InMemoryDataProvider;
}
