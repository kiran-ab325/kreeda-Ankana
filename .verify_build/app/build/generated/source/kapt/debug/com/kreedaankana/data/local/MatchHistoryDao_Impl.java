package com.kreedaankana.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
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
public final class MatchHistoryDao_Impl implements MatchHistoryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MatchHistoryEntity> __insertionAdapterOfMatchHistoryEntity;

  public MatchHistoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMatchHistoryEntity = new EntityInsertionAdapter<MatchHistoryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `match_history` (`id`,`sport`,`teamA`,`teamB`,`scoreA`,`scoreB`,`playedOn`,`verifiedByBothCaptains`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MatchHistoryEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getSport() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getSport());
        }
        if (entity.getTeamA() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTeamA());
        }
        if (entity.getTeamB() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTeamB());
        }
        statement.bindLong(5, entity.getScoreA());
        statement.bindLong(6, entity.getScoreB());
        if (entity.getPlayedOn() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPlayedOn());
        }
        statement.bindLong(8, entity.getVerifiedByBothCaptains());
      }
    };
  }

  @Override
  public Object upsert(final MatchHistoryEntity result,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMatchHistoryEntity.insert(result);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MatchHistoryEntity>> observeResults() {
    final String _sql = "SELECT * FROM match_history ORDER BY playedOn DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"match_history"}, new Callable<List<MatchHistoryEntity>>() {
      @Override
      @NonNull
      public List<MatchHistoryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSport = CursorUtil.getColumnIndexOrThrow(_cursor, "sport");
          final int _cursorIndexOfTeamA = CursorUtil.getColumnIndexOrThrow(_cursor, "teamA");
          final int _cursorIndexOfTeamB = CursorUtil.getColumnIndexOrThrow(_cursor, "teamB");
          final int _cursorIndexOfScoreA = CursorUtil.getColumnIndexOrThrow(_cursor, "scoreA");
          final int _cursorIndexOfScoreB = CursorUtil.getColumnIndexOrThrow(_cursor, "scoreB");
          final int _cursorIndexOfPlayedOn = CursorUtil.getColumnIndexOrThrow(_cursor, "playedOn");
          final int _cursorIndexOfVerifiedByBothCaptains = CursorUtil.getColumnIndexOrThrow(_cursor, "verifiedByBothCaptains");
          final List<MatchHistoryEntity> _result = new ArrayList<MatchHistoryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MatchHistoryEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpSport;
            if (_cursor.isNull(_cursorIndexOfSport)) {
              _tmpSport = null;
            } else {
              _tmpSport = _cursor.getString(_cursorIndexOfSport);
            }
            final String _tmpTeamA;
            if (_cursor.isNull(_cursorIndexOfTeamA)) {
              _tmpTeamA = null;
            } else {
              _tmpTeamA = _cursor.getString(_cursorIndexOfTeamA);
            }
            final String _tmpTeamB;
            if (_cursor.isNull(_cursorIndexOfTeamB)) {
              _tmpTeamB = null;
            } else {
              _tmpTeamB = _cursor.getString(_cursorIndexOfTeamB);
            }
            final int _tmpScoreA;
            _tmpScoreA = _cursor.getInt(_cursorIndexOfScoreA);
            final int _tmpScoreB;
            _tmpScoreB = _cursor.getInt(_cursorIndexOfScoreB);
            final String _tmpPlayedOn;
            if (_cursor.isNull(_cursorIndexOfPlayedOn)) {
              _tmpPlayedOn = null;
            } else {
              _tmpPlayedOn = _cursor.getString(_cursorIndexOfPlayedOn);
            }
            final int _tmpVerifiedByBothCaptains;
            _tmpVerifiedByBothCaptains = _cursor.getInt(_cursorIndexOfVerifiedByBothCaptains);
            _item = new MatchHistoryEntity(_tmpId,_tmpSport,_tmpTeamA,_tmpTeamB,_tmpScoreA,_tmpScoreB,_tmpPlayedOn,_tmpVerifiedByBothCaptains);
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
