package com.kreedaankana.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ChallengeDao_Impl implements ChallengeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ChallengeEntity> __insertionAdapterOfChallengeEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  public ChallengeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfChallengeEntity = new EntityInsertionAdapter<ChallengeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `challenges` (`id`,`challengerTeamId`,`challengerTeamName`,`challengerVillage`,`sport`,`targetDate`,`status`,`timestamp`,`acceptedByTeamName`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChallengeEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getChallengerTeamId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getChallengerTeamId());
        }
        if (entity.getChallengerTeamName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getChallengerTeamName());
        }
        if (entity.getChallengerVillage() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getChallengerVillage());
        }
        if (entity.getSport() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSport());
        }
        if (entity.getTargetDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getTargetDate());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getStatus());
        }
        statement.bindLong(8, entity.getTimestamp());
        if (entity.getAcceptedByTeamName() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAcceptedByTeamName());
        }
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE challenges SET status = ?, acceptedByTeamName = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final ChallengeEntity challenge,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChallengeEntity.insert(challenge);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStatus(final String id, final String status, final String acceptedByTeamName,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
        int _argIndex = 1;
        if (status == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, status);
        }
        _argIndex = 2;
        if (acceptedByTeamName == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, acceptedByTeamName);
        }
        _argIndex = 3;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ChallengeEntity>> observeChallenges() {
    final String _sql = "SELECT * FROM challenges ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"challenges"}, new Callable<List<ChallengeEntity>>() {
      @Override
      @NonNull
      public List<ChallengeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengerTeamId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengerTeamId");
          final int _cursorIndexOfChallengerTeamName = CursorUtil.getColumnIndexOrThrow(_cursor, "challengerTeamName");
          final int _cursorIndexOfChallengerVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "challengerVillage");
          final int _cursorIndexOfSport = CursorUtil.getColumnIndexOrThrow(_cursor, "sport");
          final int _cursorIndexOfTargetDate = CursorUtil.getColumnIndexOrThrow(_cursor, "targetDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfAcceptedByTeamName = CursorUtil.getColumnIndexOrThrow(_cursor, "acceptedByTeamName");
          final List<ChallengeEntity> _result = new ArrayList<ChallengeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ChallengeEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpChallengerTeamId;
            if (_cursor.isNull(_cursorIndexOfChallengerTeamId)) {
              _tmpChallengerTeamId = null;
            } else {
              _tmpChallengerTeamId = _cursor.getString(_cursorIndexOfChallengerTeamId);
            }
            final String _tmpChallengerTeamName;
            if (_cursor.isNull(_cursorIndexOfChallengerTeamName)) {
              _tmpChallengerTeamName = null;
            } else {
              _tmpChallengerTeamName = _cursor.getString(_cursorIndexOfChallengerTeamName);
            }
            final String _tmpChallengerVillage;
            if (_cursor.isNull(_cursorIndexOfChallengerVillage)) {
              _tmpChallengerVillage = null;
            } else {
              _tmpChallengerVillage = _cursor.getString(_cursorIndexOfChallengerVillage);
            }
            final String _tmpSport;
            if (_cursor.isNull(_cursorIndexOfSport)) {
              _tmpSport = null;
            } else {
              _tmpSport = _cursor.getString(_cursorIndexOfSport);
            }
            final String _tmpTargetDate;
            if (_cursor.isNull(_cursorIndexOfTargetDate)) {
              _tmpTargetDate = null;
            } else {
              _tmpTargetDate = _cursor.getString(_cursorIndexOfTargetDate);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpAcceptedByTeamName;
            if (_cursor.isNull(_cursorIndexOfAcceptedByTeamName)) {
              _tmpAcceptedByTeamName = null;
            } else {
              _tmpAcceptedByTeamName = _cursor.getString(_cursorIndexOfAcceptedByTeamName);
            }
            _item = new ChallengeEntity(_tmpId,_tmpChallengerTeamId,_tmpChallengerTeamName,_tmpChallengerVillage,_tmpSport,_tmpTargetDate,_tmpStatus,_tmpTimestamp,_tmpAcceptedByTeamName);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
