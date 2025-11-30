package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.PerformanceType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: HistorySeries.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/publicApi/HistorySeries;", "", StringLookupFactory.KEY_DATE, "", "marketValue", "", "netContribution", "performanceMoneyWeighted", "performanceTimeWeighted", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "mMarketValue", "getMarketValue", "()D", "mNetContribution", "getNetContribution", "getPerformance", "performanceType", "Lcom/moneyfarm/data/enum/PerformanceType;", "(Lcom/moneyfarm/data/enum/PerformanceType;)Ljava/lang/Double;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HistorySeries {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String date;
    private Double mMarketValue;
    private Double mNetContribution;
    private final Double performanceMoneyWeighted;
    private final Double performanceTimeWeighted;

    public HistorySeries(String str, Double d, Double d2, Double d3, Double d4) {
        this.date = str;
        this.performanceMoneyWeighted = d3;
        this.performanceTimeWeighted = d4;
        this.mMarketValue = d;
        this.mNetContribution = d2;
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

    public final double getNetContribution() {
        Double d = this.mNetContribution;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final Double getPerformance(PerformanceType performanceType) {
        return performanceType == PerformanceType.TimeWeighted ? this.performanceTimeWeighted : this.performanceMoneyWeighted;
    }

    /* compiled from: HistorySeries.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u00020\n2\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/publicApi/HistorySeries$Companion;", "", "<init>", "()V", "filter", "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "items", "", "filterNetContribution", "", "([Lcom/moneyfarm/data/publicApi/HistorySeries;Z)Ljava/util/List;", "isValid", "([Lcom/moneyfarm/data/publicApi/HistorySeries;Z)Z", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<HistorySeries> filter(HistorySeries[] items, boolean filterNetContribution) {
            List filterNotNull;
            if (!filterNetContribution) {
                if (items != null) {
                    return ArraysKt.filterNotNull(items);
                }
                return null;
            }
            if (items == null || (filterNotNull = ArraysKt.filterNotNull(items)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : filterNotNull) {
                if (((HistorySeries) obj).getNetContribution() > 0.0d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final boolean isValid(HistorySeries[] items, boolean filterNetContribution) {
            List<HistorySeries> filter = filter(items, filterNetContribution);
            List<HistorySeries> list = filter;
            if (list != null && !list.isEmpty()) {
                if (filter.size() == 1) {
                    HistorySeries historySeries = (HistorySeries) CollectionsKt.firstOrNull((List) filter);
                    String date = historySeries != null ? historySeries.getDate() : null;
                    return (date == null || date.length() == 0) ? false : true;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : filter) {
                    String date2 = ((HistorySeries) obj).getDate();
                    if (!(date2 == null || date2.length() == 0)) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((HistorySeries) obj2).getDate())) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 1) {
                    return true;
                }
            }
            return false;
        }
    }
}
