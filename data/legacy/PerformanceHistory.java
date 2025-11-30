package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PerformanceHistory.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000eJ%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\n\n\u0002\u0010\u0015\u0012\u0004\b\u0014\u0010\u0003R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\n\n\u0002\u0010\u0015\u0012\u0004\b\u0019\u0010\u0003R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R(\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0015\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/legacy/PerformanceHistory;", "", "<init>", "()V", "seen0", "", StringLookupFactory.KEY_DATE, "", "mMarketValue", "", "mPerformance", "mNetContribution", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDate$annotations", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "getMMarketValue$annotations", "Ljava/lang/Double;", "marketValue", "getMarketValue", "()D", "getMPerformance$annotations", "performance", "getPerformance", "getMNetContribution$annotations", "getMNetContribution", "()Ljava/lang/Double;", "setMNetContribution", "(Ljava/lang/Double;)V", "netContribution", "getNetContribution", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class PerformanceHistory {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(StringLookupFactory.KEY_DATE)
    private String date;

    @SerializedName("marketValue")
    private Double mMarketValue;

    @SerializedName("netContribution")
    private Double mNetContribution;

    @SerializedName("performance")
    private Double mPerformance;

    @SerialName(StringLookupFactory.KEY_DATE)
    public static /* synthetic */ void getDate$annotations() {
    }

    @SerialName("marketValue")
    private static /* synthetic */ void getMMarketValue$annotations() {
    }

    @SerialName("netContribution")
    public static /* synthetic */ void getMNetContribution$annotations() {
    }

    @SerialName("performance")
    private static /* synthetic */ void getMPerformance$annotations() {
    }

    public PerformanceHistory() {
    }

    public /* synthetic */ PerformanceHistory(int i, String str, Double d, Double d2, Double d3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.date = null;
        } else {
            this.date = str;
        }
        if ((i & 2) == 0) {
            this.mMarketValue = null;
        } else {
            this.mMarketValue = d;
        }
        if ((i & 4) == 0) {
            this.mPerformance = null;
        } else {
            this.mPerformance = d2;
        }
        if ((i & 8) == 0) {
            this.mNetContribution = null;
        } else {
            this.mNetContribution = d3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PerformanceHistory self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.date != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.date);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mMarketValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.mMarketValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mPerformance != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.mPerformance);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.mNetContribution == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.mNetContribution);
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final double getMarketValue() {
        Double d = this.mMarketValue;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final double getPerformance() {
        Double d = this.mPerformance;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final Double getMNetContribution() {
        return this.mNetContribution;
    }

    public final void setMNetContribution(Double d) {
        this.mNetContribution = d;
    }

    public final double getNetContribution() {
        Double d = this.mNetContribution;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    /* compiled from: PerformanceHistory.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u00020\n2\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/legacy/PerformanceHistory$Companion;", "", "<init>", "()V", "filter", "", "Lcom/moneyfarm/data/legacy/PerformanceHistory;", "items", "", "filterNetContribution", "", "([Lcom/moneyfarm/data/legacy/PerformanceHistory;Z)Ljava/util/List;", "isValid", "([Lcom/moneyfarm/data/legacy/PerformanceHistory;Z)Z", "get", StringLookupFactory.KEY_DATE, "", "performance", "", "(Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/legacy/PerformanceHistory;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PerformanceHistory> serializer() {
            return PerformanceHistory$$serializer.INSTANCE;
        }

        public final List<PerformanceHistory> filter(PerformanceHistory[] items, boolean filterNetContribution) {
            if (items == null) {
                return null;
            }
            List<PerformanceHistory> filterNotNull = ArraysKt.filterNotNull(items);
            if (!filterNetContribution) {
                return filterNotNull;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : filterNotNull) {
                if (((PerformanceHistory) obj).getNetContribution() > 0.0d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final boolean isValid(PerformanceHistory[] items, boolean filterNetContribution) {
            List<PerformanceHistory> filter = filter(items, filterNetContribution);
            List<PerformanceHistory> list = filter;
            if (list != null && !list.isEmpty()) {
                if (filter.size() == 1) {
                    PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.firstOrNull((List) filter);
                    String date = performanceHistory != null ? performanceHistory.getDate() : null;
                    return (date == null || date.length() == 0) ? false : true;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : filter) {
                    String date2 = ((PerformanceHistory) obj).getDate();
                    if (!(date2 == null || date2.length() == 0)) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((PerformanceHistory) obj2).getDate())) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 1) {
                    return true;
                }
            }
            return false;
        }

        public final PerformanceHistory get(String date, Double performance) {
            PerformanceHistory performanceHistory = new PerformanceHistory();
            performanceHistory.setDate(date);
            performanceHistory.mPerformance = performance;
            return performanceHistory;
        }
    }
}
