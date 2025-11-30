package com.moneyfarm.domain.entities.portfolioInstrument;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.SortTypeEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentsSortFieldEntity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "Landroid/os/Parcelable;", "", "key", "", "preferredOrder", "Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;)V", "getKey", "()Ljava/lang/String;", "getPreferredOrder", "()Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;", "Name", "Capitalization", "LatestPrice", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentsSortFieldEntity implements KeyEnum, Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentsSortFieldEntity[] $VALUES;
    public static final Parcelable.Creator<InstrumentsSortFieldEntity> CREATOR;
    private final String key;
    private final SortTypeEntity.Order preferredOrder;
    public static final InstrumentsSortFieldEntity Name = new InstrumentsSortFieldEntity("Name", 0, "name", SortTypeEntity.Order.Ascending);
    public static final InstrumentsSortFieldEntity Capitalization = new InstrumentsSortFieldEntity("Capitalization", 1, "capitalization", SortTypeEntity.Order.Descending);
    public static final InstrumentsSortFieldEntity LatestPrice = new InstrumentsSortFieldEntity("LatestPrice", 2, "latestPrice", SortTypeEntity.Order.Descending);

    private static final /* synthetic */ InstrumentsSortFieldEntity[] $values() {
        return new InstrumentsSortFieldEntity[]{Name, Capitalization, LatestPrice};
    }

    public static EnumEntries<InstrumentsSortFieldEntity> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentsSortFieldEntity valueOf(String str) {
        return (InstrumentsSortFieldEntity) Enum.valueOf(InstrumentsSortFieldEntity.class, str);
    }

    public static InstrumentsSortFieldEntity[] values() {
        return (InstrumentsSortFieldEntity[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    private InstrumentsSortFieldEntity(String str, int i, String str2, SortTypeEntity.Order order) {
        this.key = str2;
        this.preferredOrder = order;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    public final SortTypeEntity.Order getPreferredOrder() {
        return this.preferredOrder;
    }

    static {
        InstrumentsSortFieldEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        CREATOR = new Parcelable.Creator<InstrumentsSortFieldEntity>() { // from class: com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentsSortFieldEntity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return InstrumentsSortFieldEntity.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentsSortFieldEntity[] newArray(int i) {
                return new InstrumentsSortFieldEntity[i];
            }
        };
    }
}
