package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.KeyEnum;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: BankAccount.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \u00192\u00020\u0001:\u0004\u0016\u0017\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount;", "Ljava/io/Serializable;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "holderName", "getHolderName", "setHolderName", "accountNumber", "getAccountNumber", "setAccountNumber", "directDebit", "Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit;", "getDirectDebit", "()Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit;", "setDirectDebit", "(Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit;)V", "IBAN", "SortCode", "DirectDebit", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class BankAccount implements Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String accountNumber;
    private DirectDebit directDebit = new DirectDebit(MapsKt.emptyMap());
    private String holderName;
    private String id;

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getHolderName() {
        return this.holderName;
    }

    public final void setHolderName(String str) {
        this.holderName = str;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final DirectDebit getDirectDebit() {
        return this.directDebit;
    }

    public final void setDirectDebit(DirectDebit directDebit) {
        Intrinsics.checkNotNullParameter(directDebit, "<set-?>");
        this.directDebit = directDebit;
    }

    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount$IBAN;", "Lcom/moneyfarm/data/legacy/BankAccount;", "map", "", "<init>", "(Ljava/util/Map;)V", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class IBAN extends BankAccount {
        public IBAN(Map<?, ?> map) {
            Object obj = map != null ? map.get("bankAccountId") : null;
            setId(obj instanceof String ? (String) obj : null);
            Object obj2 = map != null ? map.get("holderName") : null;
            setHolderName(obj2 instanceof String ? (String) obj2 : null);
            Object obj3 = map != null ? map.get("accountNumber") : null;
            setAccountNumber(obj3 instanceof String ? (String) obj3 : null);
            Object obj4 = map != null ? map.get("directDebit") : null;
            setDirectDebit(new DirectDebit(obj4 instanceof Map ? (Map) obj4 : null));
        }
    }

    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount$SortCode;", "Lcom/moneyfarm/data/legacy/BankAccount;", "map", "", "<init>", "(Ljava/util/Map;)V", "sortCode", "", "getSortCode", "()Ljava/lang/String;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SortCode extends BankAccount {
        private final String sortCode;

        public SortCode(Map<?, ?> map) {
            Object obj = map != null ? map.get("bankAccountId") : null;
            setId(obj instanceof String ? (String) obj : null);
            Object obj2 = map != null ? map.get("holderName") : null;
            setHolderName(obj2 instanceof String ? (String) obj2 : null);
            Object obj3 = map != null ? map.get("accountNumber") : null;
            setAccountNumber(obj3 instanceof String ? (String) obj3 : null);
            Object obj4 = map != null ? map.get("directDebit") : null;
            setDirectDebit(new DirectDebit(obj4 instanceof Map ? (Map) obj4 : null));
            Object obj5 = map != null ? map.get("sortCode") : null;
            this.sortCode = obj5 instanceof String ? (String) obj5 : null;
        }

        public final String getSortCode() {
            return this.sortCode;
        }
    }

    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit;", "Ljava/io/Serializable;", "map", "", "<init>", "(Ljava/util/Map;)V", "status", "Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit$StatusFlag;", "getStatus", "()Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit$StatusFlag;", "StatusFlag", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DirectDebit implements Serializable {
        private final StatusFlag status;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: BankAccount.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount$DirectDebit$StatusFlag;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DONE", "PENDING", "TODO", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class StatusFlag implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ StatusFlag[] $VALUES;
            public static final StatusFlag DONE = new StatusFlag("DONE", 0, "DONE");
            public static final StatusFlag PENDING = new StatusFlag("PENDING", 1, "PENDING");
            public static final StatusFlag TODO = new StatusFlag("TODO", 2, "TODO");
            private final String key;

            private static final /* synthetic */ StatusFlag[] $values() {
                return new StatusFlag[]{DONE, PENDING, TODO};
            }

            public static EnumEntries<StatusFlag> getEntries() {
                return $ENTRIES;
            }

            public static StatusFlag valueOf(String str) {
                return (StatusFlag) Enum.valueOf(StatusFlag.class, str);
            }

            public static StatusFlag[] values() {
                return (StatusFlag[]) $VALUES.clone();
            }

            private StatusFlag(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                StatusFlag[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public DirectDebit(Map<?, ?> map) {
            StatusFlag statusFlag = null;
            Object obj = map != null ? map.get("status") : null;
            String str = obj instanceof String ? (String) obj : null;
            StatusFlag[] values = StatusFlag.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StatusFlag statusFlag2 = values[i];
                StatusFlag statusFlag3 = statusFlag2;
                if (str != null && StringsKt.equals(str, statusFlag3.getKey(), true)) {
                    statusFlag = statusFlag2;
                    break;
                }
                i++;
            }
            this.status = statusFlag;
        }

        public final StatusFlag getStatus() {
            return this.status;
        }
    }

    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/legacy/BankAccount$Companion;", "", "<init>", "()V", "getList", "", "Lcom/moneyfarm/data/legacy/BankAccount;", "list", "platform", "Lcom/moneyfarm/data/enum/Platform;", "get", "map", "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: BankAccount.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.UK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<BankAccount> getList(List<?> list, Platform platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                BankAccount bankAccount = BankAccount.INSTANCE.get(obj instanceof Map ? (Map) obj : null, platform);
                if (bankAccount != null) {
                    arrayList.add(bankAccount);
                }
            }
            return arrayList;
        }

        public final BankAccount get(Map<?, ?> map, Platform platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            if (map == null) {
                return null;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                return new SortCode(map);
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new IBAN(map);
        }
    }
}
