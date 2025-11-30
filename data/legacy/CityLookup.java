package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.CityLookup;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.apache.commons.text.WordUtils;

/* compiled from: CityLookup.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\bHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\r¨\u0006#"}, d2 = {"Lcom/moneyfarm/data/legacy/CityLookup;", "", Geo.JsonKeys.CITY, "", "province", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCity$annotations", "()V", "getProvince$annotations", "getCity", "getProvince", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class CityLookup {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(Geo.JsonKeys.CITY)
    public final String city;

    @SerializedName("province")
    public final String province;

    /* JADX WARN: Multi-variable type inference failed */
    public CityLookup() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ CityLookup copy$default(CityLookup cityLookup, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cityLookup.city;
        }
        if ((i & 2) != 0) {
            str2 = cityLookup.province;
        }
        return cityLookup.copy(str, str2);
    }

    @SerialName(Geo.JsonKeys.CITY)
    public static /* synthetic */ void getCity$annotations() {
    }

    @SerialName("province")
    public static /* synthetic */ void getProvince$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    public final CityLookup copy(String city, String province) {
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(province, "province");
        return new CityLookup(city, province);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CityLookup)) {
            return false;
        }
        CityLookup cityLookup = (CityLookup) other;
        return Intrinsics.areEqual(this.city, cityLookup.city) && Intrinsics.areEqual(this.province, cityLookup.province);
    }

    public int hashCode() {
        return (this.city.hashCode() * 31) + this.province.hashCode();
    }

    public String toString() {
        return "CityLookup(city=" + this.city + ", province=" + this.province + ")";
    }

    public /* synthetic */ CityLookup(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.city = "";
        } else {
            this.city = str;
        }
        if ((i & 2) == 0) {
            this.province = "";
        } else {
            this.province = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(CityLookup self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.city, "")) {
            output.encodeStringElement(serialDesc, 0, self.city);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.province, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 1, self.province);
    }

    public CityLookup(String city, String province) {
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(province, "province");
        this.city = city;
        this.province = province;
    }

    public /* synthetic */ CityLookup(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    public final String getCity() {
        String capitalizeFully = WordUtils.capitalizeFully(this.city);
        Intrinsics.checkNotNullExpressionValue(capitalizeFully, "capitalizeFully(...)");
        return capitalizeFully;
    }

    public final String getProvince() {
        String upperCase = this.province.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* compiled from: CityLookup.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005J \u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/data/legacy/CityLookup$Companion;", "", "<init>", "()V", "toStringList", "", "", "source", "Lcom/moneyfarm/data/legacy/CityLookup;", "sort", "", "key", "items", "", "compareFields", "", RRWebVideoEvent.JsonKeys.LEFT, "right", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CityLookup> serializer() {
            return CityLookup$$serializer.INSTANCE;
        }

        public final List<String> toStringList(List<CityLookup> source) {
            if (source == null) {
                source = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : source) {
                CityLookup cityLookup = (CityLookup) obj;
                if (!StringsKt.isBlank(cityLookup.city) && !StringsKt.isBlank(cityLookup.province)) {
                    arrayList.add(obj);
                }
            }
            ArrayList<CityLookup> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (CityLookup cityLookup2 : arrayList2) {
                String capitalizeFully = WordUtils.capitalizeFully(cityLookup2.city);
                String upperCase = cityLookup2.province.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList3.add(capitalizeFully + " (" + upperCase + ")");
            }
            return arrayList3;
        }

        public final void sort(String key, List<CityLookup> items) {
            final String str;
            List<CityLookup> list = items;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (key != null) {
                str = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            final Function2 function2 = new Function2() { // from class: com.moneyfarm.data.legacy.CityLookup$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int sort$lambda$3;
                    sort$lambda$3 = CityLookup.Companion.sort$lambda$3(str, (CityLookup) obj, (CityLookup) obj2);
                    return Integer.valueOf(sort$lambda$3);
                }
            };
            CollectionsKt.sortWith(items, new Comparator() { // from class: com.moneyfarm.data.legacy.CityLookup$Companion$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int sort$lambda$4;
                    sort$lambda$4 = CityLookup.Companion.sort$lambda$4(Function2.this, obj, obj2);
                    return sort$lambda$4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sort$lambda$4(Function2 function2, Object obj, Object obj2) {
            return ((Number) function2.invoke(obj, obj2)).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sort$lambda$3(String str, CityLookup cityLookup, CityLookup cityLookup2) {
            Integer valueOf = Integer.valueOf(CityLookup.INSTANCE.compareFields(cityLookup.city, cityLookup2.city, str));
            if (valueOf.intValue() == 0) {
                valueOf = null;
            }
            return valueOf != null ? valueOf.intValue() : CityLookup.INSTANCE.compareFields(cityLookup.province, cityLookup2.province, str);
        }

        private final int compareFields(String left, String right, String key) {
            if (left.length() == 0) {
                return 1;
            }
            if (right.length() == 0) {
                return -1;
            }
            String lowerCase = left.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = right.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.startsWith$default(lowerCase, key, false, 2, (Object) null) && !StringsKt.startsWith$default(lowerCase2, key, false, 2, (Object) null)) {
                return -1;
            }
            if (StringsKt.startsWith$default(lowerCase, key, false, 2, (Object) null) || !StringsKt.startsWith$default(lowerCase2, key, false, 2, (Object) null)) {
                return lowerCase.compareTo(lowerCase2);
            }
            return 1;
        }
    }
}
