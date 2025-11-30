package com.moneyfarm.domain.entities.portfolioInstrument;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CorporateActionSortFieldEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionSortFieldEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "Landroid/os/Parcelable;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ExDate", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionSortFieldEntity implements KeyEnum, Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CorporateActionSortFieldEntity[] $VALUES;
    public static final Parcelable.Creator<CorporateActionSortFieldEntity> CREATOR;
    public static final CorporateActionSortFieldEntity ExDate = new CorporateActionSortFieldEntity("ExDate", 0, "exDate");
    private final String key;

    private static final /* synthetic */ CorporateActionSortFieldEntity[] $values() {
        return new CorporateActionSortFieldEntity[]{ExDate};
    }

    public static EnumEntries<CorporateActionSortFieldEntity> getEntries() {
        return $ENTRIES;
    }

    public static CorporateActionSortFieldEntity valueOf(String str) {
        return (CorporateActionSortFieldEntity) Enum.valueOf(CorporateActionSortFieldEntity.class, str);
    }

    public static CorporateActionSortFieldEntity[] values() {
        return (CorporateActionSortFieldEntity[]) $VALUES.clone();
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

    private CorporateActionSortFieldEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        CorporateActionSortFieldEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        CREATOR = new Parcelable.Creator<CorporateActionSortFieldEntity>() { // from class: com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionSortFieldEntity.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CorporateActionSortFieldEntity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return CorporateActionSortFieldEntity.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CorporateActionSortFieldEntity[] newArray(int i) {
                return new CorporateActionSortFieldEntity[i];
            }
        };
    }
}
