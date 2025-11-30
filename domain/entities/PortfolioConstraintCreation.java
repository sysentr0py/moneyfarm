package com.moneyfarm.domain.entities;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioConstraintCreation.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0005\"#$%&BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "", "filter", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Filter;", "fields", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "range", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "zeroAllowed", "", "reason", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Reason;", "thresholds", "Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;", "<init>", "(Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Filter;[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;ZLcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Reason;[Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;)V", "getFilter", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Filter;", "getFields", "()[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "getRange", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "getZeroAllowed", "()Z", "getReason", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Reason;", "getThresholds", "()[Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;", "[Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;", "checkAmount", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "Companion", "Field", "Reason", "ConstraintManager", "Filter", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioConstraintCreation {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Field[] fields;
    private final Filter filter;
    private final PortfolioConstraintAmountRange range;
    private final Reason reason;
    private final PortfolioConstraintThresholdsAmountRange[] thresholds;
    private final boolean zeroAllowed;

    public PortfolioConstraintCreation() {
        this(null, null, null, false, null, null, 63, null);
    }

    public PortfolioConstraintCreation(Filter filter, Field[] fields, PortfolioConstraintAmountRange range, boolean z, Reason reason, PortfolioConstraintThresholdsAmountRange[] portfolioConstraintThresholdsAmountRangeArr) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(range, "range");
        this.filter = filter;
        this.fields = fields;
        this.range = range;
        this.zeroAllowed = z;
        this.reason = reason;
        this.thresholds = portfolioConstraintThresholdsAmountRangeArr;
    }

    public /* synthetic */ PortfolioConstraintCreation(Filter filter, Field[] fieldArr, PortfolioConstraintAmountRange portfolioConstraintAmountRange, boolean z, Reason reason, PortfolioConstraintThresholdsAmountRange[] portfolioConstraintThresholdsAmountRangeArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : filter, (i & 2) != 0 ? new Field[0] : fieldArr, (i & 4) != 0 ? new PortfolioConstraintAmountRange(null, null, 3, null) : portfolioConstraintAmountRange, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : reason, (i & 32) != 0 ? null : portfolioConstraintThresholdsAmountRangeArr);
    }

    public final Filter getFilter() {
        return this.filter;
    }

    public final Field[] getFields() {
        return this.fields;
    }

    public final PortfolioConstraintAmountRange getRange() {
        return this.range;
    }

    public final boolean getZeroAllowed() {
        return this.zeroAllowed;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final PortfolioConstraintThresholdsAmountRange[] getThresholds() {
        return this.thresholds;
    }

    /* compiled from: PortfolioConstraintCreation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\bH\u0007J-\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00052\u0016\u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0014J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Companion;", "", "<init>", "()V", "parseConstraints", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "map", "", "", "(Ljava/util/Map;)[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "getFields", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "list", "", "(Ljava/util/List;)[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "getFilter", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Filter;", "getThresholds", "Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;", "(Ljava/util/List;)[Lcom/moneyfarm/domain/entities/PortfolioConstraintThresholdsAmountRange;", "getConstraint", "field", "constraints", "manager", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$ConstraintManager;", "(Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$ConstraintManager;)Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioConstraintCreation[] parseConstraints(Map<String, ? extends Object> map) {
            Reason reason;
            if (map == null) {
                return new PortfolioConstraintCreation[0];
            }
            Object obj = map.get("constraints");
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map2 != null ? map2.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT) : null;
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list == null) {
                return new PortfolioConstraintCreation[0];
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof Map) {
                    Map map3 = (Map) obj3;
                    Object obj4 = map3.get("given");
                    Map<?, ?> map4 = obj4 instanceof Map ? (Map) obj4 : null;
                    if (map4 == null) {
                        map4 = MapsKt.emptyMap();
                    }
                    Object obj5 = map3.get("check");
                    Map map5 = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map5 == null) {
                        map5 = MapsKt.emptyMap();
                    }
                    Object obj6 = map5.get("min");
                    Number number = obj6 instanceof Number ? (Number) obj6 : null;
                    double doubleValue = number != null ? number.doubleValue() : 0.0d;
                    Object obj7 = map5.get("max");
                    Number number2 = obj7 instanceof Number ? (Number) obj7 : null;
                    double doubleValue2 = number2 != null ? number2.doubleValue() : Double.MAX_VALUE;
                    Object obj8 = map5.get("canBeZero");
                    Boolean bool = obj8 instanceof Boolean ? (Boolean) obj8 : null;
                    boolean booleanValue = bool != null ? bool.booleanValue() : true;
                    Object obj9 = map3.get("typesToSum");
                    List<?> list2 = obj9 instanceof List ? (List) obj9 : null;
                    if (list2 == null) {
                        list2 = CollectionsKt.emptyList();
                    }
                    Object obj10 = map3.get("reason");
                    String str = obj10 instanceof String ? (String) obj10 : null;
                    Object obj11 = map5.get("thresholds");
                    List<? extends Map<?, ?>> list3 = obj11 instanceof List ? (List) obj11 : null;
                    if (list3 == null) {
                        list3 = CollectionsKt.emptyList();
                    }
                    Filter filter = PortfolioConstraintCreation.INSTANCE.getFilter(map4);
                    Field[] fields = PortfolioConstraintCreation.INSTANCE.getFields(list2);
                    BigDecimal valueOf = BigDecimal.valueOf(doubleValue);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                    BigDecimal valueOf2 = BigDecimal.valueOf(doubleValue2);
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                    PortfolioConstraintAmountRange portfolioConstraintAmountRange = new PortfolioConstraintAmountRange(valueOf, valueOf2);
                    Reason[] values = Reason.values();
                    int length = values.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            reason = null;
                            break;
                        }
                        reason = values[i];
                        Reason reason2 = reason;
                        if (str != null && StringsKt.equals(str, reason2.getKey(), true)) {
                            break;
                        }
                        i++;
                    }
                    arrayList.add(new PortfolioConstraintCreation(filter, fields, portfolioConstraintAmountRange, booleanValue, reason, PortfolioConstraintCreation.INSTANCE.getThresholds(list3)));
                }
            }
            return (PortfolioConstraintCreation[]) arrayList.toArray(new PortfolioConstraintCreation[0]);
        }

        public final Field[] getFields(List<?> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (Object obj : list) {
                    Field field = null;
                    String str = obj instanceof String ? (String) obj : null;
                    Field[] values = Field.values();
                    int length = values.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Field field2 = values[i];
                        Field field3 = field2;
                        if (str != null && StringsKt.equals(str, field3.getKey(), true)) {
                            field = field2;
                            break;
                        }
                        i++;
                    }
                    Field field4 = field;
                    if (field4 != null) {
                        arrayList.add(field4);
                    }
                }
            }
            return (Field[]) arrayList.toArray(new Field[0]);
        }

        public final Filter getFilter(Map<?, ?> map) {
            Object obj = map != null ? map.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT) : null;
            Map map2 = obj instanceof Map ? (Map) obj : null;
            if (map2 == null) {
                return null;
            }
            Object obj2 = map2.get("typesToSum");
            List<?> list = obj2 instanceof List ? (List) obj2 : null;
            Object obj3 = map2.get("min");
            Number number = obj3 instanceof Number ? (Number) obj3 : null;
            double doubleValue = number != null ? number.doubleValue() : 0.0d;
            Object obj4 = map2.get("max");
            Number number2 = obj4 instanceof Number ? (Number) obj4 : null;
            double doubleValue2 = number2 != null ? number2.doubleValue() : Double.MAX_VALUE;
            Field[] fields = getFields(list);
            BigDecimal valueOf = BigDecimal.valueOf(doubleValue);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal valueOf2 = BigDecimal.valueOf(doubleValue2);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            return new Filter(fields, new PortfolioConstraintAmountRange(valueOf, valueOf2));
        }

        public final PortfolioConstraintThresholdsAmountRange[] getThresholds(List<? extends Map<?, ?>> list) {
            PortfolioConstraintThresholdsAmountRange portfolioConstraintThresholdsAmountRange;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                Object obj = map.get("type");
                String str = obj instanceof String ? (String) obj : null;
                if (str != null) {
                    Object obj2 = map.get("min");
                    Number number = obj2 instanceof Number ? (Number) obj2 : null;
                    BigDecimal valueOf = BigDecimal.valueOf(number != null ? number.doubleValue() : 0.0d);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                    Object obj3 = map.get("max");
                    Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                    BigDecimal valueOf2 = BigDecimal.valueOf(number2 != null ? number2.doubleValue() : Double.MAX_VALUE);
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                    portfolioConstraintThresholdsAmountRange = new PortfolioConstraintThresholdsAmountRange(str, new PortfolioConstraintAmountRange(valueOf, valueOf2));
                } else {
                    portfolioConstraintThresholdsAmountRange = null;
                }
                if (portfolioConstraintThresholdsAmountRange != null) {
                    arrayList.add(portfolioConstraintThresholdsAmountRange);
                }
            }
            return (PortfolioConstraintThresholdsAmountRange[]) arrayList.toArray(new PortfolioConstraintThresholdsAmountRange[0]);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            return new com.moneyfarm.domain.entities.PortfolioConstraintCreation(null, null, null, false, null, null, 63, null);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final PortfolioConstraintCreation getConstraint(Field field, PortfolioConstraintCreation[] constraints, ConstraintManager manager) {
            PortfolioConstraintCreation portfolioConstraintCreation;
            Filter filter;
            PortfolioConstraintAmountRange range;
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            Intrinsics.checkNotNullParameter(manager, "manager");
            int length = constraints.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    portfolioConstraintCreation = null;
                    break;
                }
                portfolioConstraintCreation = constraints[i];
                if (portfolioConstraintCreation.getFields().length == 1 && ArraysKt.contains(portfolioConstraintCreation.getFields(), field) && ((filter = portfolioConstraintCreation.getFilter()) == null || (range = filter.getRange()) == null || range.contains(manager.getAmount(portfolioConstraintCreation.getFilter().getFields())))) {
                    break;
                }
                i++;
            }
            return portfolioConstraintCreation;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioConstraintCreation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OneTimePersonal", "OneTimeEmployer", "OneTimeTransfer", "MonthlyPersonal", "MonthlyEmployer", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Field implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Field[] $VALUES;
        private final String key;
        public static final Field OneTimePersonal = new Field("OneTimePersonal", 0, "oneTimePersonal");
        public static final Field OneTimeEmployer = new Field("OneTimeEmployer", 1, "oneTimeEmployer");
        public static final Field OneTimeTransfer = new Field("OneTimeTransfer", 2, "oneTimeTransfer");
        public static final Field MonthlyPersonal = new Field("MonthlyPersonal", 3, "monthlyPersonal");
        public static final Field MonthlyEmployer = new Field("MonthlyEmployer", 4, "monthlyEmployer");

        private static final /* synthetic */ Field[] $values() {
            return new Field[]{OneTimePersonal, OneTimeEmployer, OneTimeTransfer, MonthlyPersonal, MonthlyEmployer};
        }

        public static EnumEntries<Field> getEntries() {
            return $ENTRIES;
        }

        public static Field valueOf(String str) {
            return (Field) Enum.valueOf(Field.class, str);
        }

        public static Field[] values() {
            return (Field[]) $VALUES.clone();
        }

        private Field(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Field[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioConstraintCreation.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Reason;", "Lcom/moneyfarm/domain/KeyEnum;", "Ljava/io/Serializable;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "MandatoryMinimumMonthlyPersonalContributionAmount", "MinimumOneTimePersonalContributionAmount", "MinimumMonthlyPersonalContributionAmount", "SippMinimumOneTimePersonalContributionAmount", "SippMinimumMonthlyPersonalContributionAmount", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Reason implements KeyEnum, Serializable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Reason[] $VALUES;
        private final String key;
        public static final Reason MandatoryMinimumMonthlyPersonalContributionAmount = new Reason("MandatoryMinimumMonthlyPersonalContributionAmount", 0, "mandatoryMinimumMonthlyPersonalContributionAmount");
        public static final Reason MinimumOneTimePersonalContributionAmount = new Reason("MinimumOneTimePersonalContributionAmount", 1, "minimumOneTimePersonalContributionAmount");
        public static final Reason MinimumMonthlyPersonalContributionAmount = new Reason("MinimumMonthlyPersonalContributionAmount", 2, "minimumMonthlyPersonalContributionAmount");
        public static final Reason SippMinimumOneTimePersonalContributionAmount = new Reason("SippMinimumOneTimePersonalContributionAmount", 3, "sippMinimumOneTimeContributionAmount");
        public static final Reason SippMinimumMonthlyPersonalContributionAmount = new Reason("SippMinimumMonthlyPersonalContributionAmount", 4, "sippMinimumMonthlyPersonalContributionAmount");

        private static final /* synthetic */ Reason[] $values() {
            return new Reason[]{MandatoryMinimumMonthlyPersonalContributionAmount, MinimumOneTimePersonalContributionAmount, MinimumMonthlyPersonalContributionAmount, SippMinimumOneTimePersonalContributionAmount, SippMinimumMonthlyPersonalContributionAmount};
        }

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        private Reason(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Reason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioConstraintCreation.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u001b\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$ConstraintManager;", "", "getOneTimePersonal", "Ljava/math/BigDecimal;", "getOneTimeEmployer", "getOneTimeTransfer", "getMonthlyPersonal", "getMonthlyEmployer", "getAmount", "fields", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "([Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;)Ljava/math/BigDecimal;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface ConstraintManager {

        /* compiled from: PortfolioConstraintCreation.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Field.values().length];
                try {
                    iArr[Field.OneTimePersonal.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Field.OneTimeEmployer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Field.OneTimeTransfer.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Field.MonthlyPersonal.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Field.MonthlyEmployer.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        BigDecimal getMonthlyEmployer();

        BigDecimal getMonthlyPersonal();

        BigDecimal getOneTimeEmployer();

        BigDecimal getOneTimePersonal();

        BigDecimal getOneTimeTransfer();

        /* compiled from: PortfolioConstraintCreation.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class DefaultImpls {
            @Deprecated
            public static BigDecimal getAmount(ConstraintManager constraintManager, Field[] fields) {
                Intrinsics.checkNotNullParameter(fields, "fields");
                return ConstraintManager.super.getAmount(fields);
            }
        }

        default BigDecimal getAmount(Field[] fields) {
            Intrinsics.checkNotNullParameter(fields, "fields");
            BigDecimal element = BigDecimal.ZERO;
            for (Field field : fields) {
                int i = WhenMappings.$EnumSwitchMapping$0[field.ordinal()];
                if (i == 1) {
                    element = element.add(getOneTimePersonal());
                } else if (i == 2) {
                    element = element.add(getOneTimeEmployer());
                } else if (i == 3) {
                    element = element.add(getOneTimeTransfer());
                } else if (i == 4) {
                    element = element.add(getMonthlyPersonal());
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    element = element.add(getMonthlyEmployer());
                }
            }
            Intrinsics.checkNotNullExpressionValue(element, "element");
            return element;
        }
    }

    /* compiled from: PortfolioConstraintCreation.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Filter;", "", "fields", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "range", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "<init>", "([Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;)V", "getFields", "()[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$Field;", "getRange", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Filter {
        private final Field[] fields;
        private final PortfolioConstraintAmountRange range;

        /* JADX WARN: Multi-variable type inference failed */
        public Filter() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Filter(Field[] fields, PortfolioConstraintAmountRange range) {
            Intrinsics.checkNotNullParameter(fields, "fields");
            Intrinsics.checkNotNullParameter(range, "range");
            this.fields = fields;
            this.range = range;
        }

        public /* synthetic */ Filter(Field[] fieldArr, PortfolioConstraintAmountRange portfolioConstraintAmountRange, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new Field[0] : fieldArr, (i & 2) != 0 ? new PortfolioConstraintAmountRange(null, null, 3, null) : portfolioConstraintAmountRange);
        }

        public final Field[] getFields() {
            return this.fields;
        }

        public final PortfolioConstraintAmountRange getRange() {
            return this.range;
        }
    }

    public final boolean checkAmount(BigDecimal amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return (amount.doubleValue() == 0.0d && this.zeroAllowed) || this.range.contains(amount);
    }
}
