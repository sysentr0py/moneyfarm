package com.moneyfarm.i18n;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.adjust.sdk.Constants;
import com.onfido.android.sdk.capture.analytics.IdentityInteractor;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: MfStringICU.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 \u00042\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU;", "", "<init>", "()V", "Companion", "ICUNumberFormat", "ICUDateFormat", "ICUPluralCategory", "ICUToken", "ICUUnknown", "ICUText", "ICUPlaceholder", "ICUNumber", "ICUDate", "ICUTime", "ICUSelect", "ICUPlural", "ICUSelectOrdinal", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfStringICU {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int PLURAL_FEW = 10;
    private static final int PLURAL_MANY = 100;
    private static final int SELECT_ORDINAL_FEW = 3;
    private static final int SELECT_ORDINAL_MANY = 4;

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b0\n2\u0006\u0010\u000f\u001a\u00020\fH\u0002J8\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b0\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0002J'\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b¢\u0006\u0002\u0010\u001dJ0\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$Companion;", "", "<init>", "()V", "PLURAL_FEW", "", "PLURAL_MANY", "SELECT_ORDINAL_FEW", "SELECT_ORDINAL_MANY", "parseSelectOptions", "", "Lkotlin/Pair;", "", "", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", TypedValues.Custom.S_STRING, "parsePluralOptions", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "few", "many", "getOffsetRange", "Lkotlin/ranges/IntRange;", "parse", "tokenize", "tokens", "format", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/i18n/MfSParam;", "(Ljava/lang/String;[Lcom/moneyfarm/i18n/MfSParam;)Ljava/lang/String;", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final List<Pair<String, List<ICUToken>>> parseSelectOptions(String string) {
            int lastIndex;
            ArrayList arrayList = new ArrayList();
            String str = string;
            if (str.length() != 0 && (lastIndex = StringsKt.getLastIndex(str)) >= 0) {
                int i = 0;
                String str2 = null;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (string.charAt(i) == '{') {
                        if (i2 == i3) {
                            str2 = StringsKt.trim((CharSequence) StringsKt.substring(string, RangesKt.until(i4, i))).toString();
                            i4 = i + 1;
                        }
                        i2++;
                    }
                    if (string.charAt(i) == '}' && i2 == (i3 = i3 + 1)) {
                        if (str2 != null) {
                            arrayList.add(TuplesKt.to(str2, tokenize$default(this, StringsKt.substring(string, RangesKt.until(i4, i)), null, 2, null)));
                        }
                        i4 = i + 1;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return arrayList;
        }

        private final List<Pair<ICUPluralCategory, List<ICUToken>>> parsePluralOptions(String string, int few, int many) {
            int lastIndex;
            ArrayList arrayList = new ArrayList();
            String str = string;
            if (str.length() != 0 && (lastIndex = StringsKt.getLastIndex(str)) >= 0) {
                int i = 0;
                String str2 = null;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (string.charAt(i) == '{') {
                        if (i2 == i3) {
                            str2 = StringsKt.trim((CharSequence) StringsKt.substring(string, RangesKt.until(i4, i))).toString();
                            i4 = i + 1;
                        }
                        i2++;
                    }
                    if (string.charAt(i) == '}' && i2 == (i3 = i3 + 1)) {
                        if (str2 != null) {
                            arrayList.add(TuplesKt.to(ICUPluralCategory.INSTANCE.get(str2, few, many), tokenize$default(this, StringsKt.substring(string, RangesKt.until(i4, i)), null, 2, null)));
                        }
                        i4 = i + 1;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return arrayList;
        }

        private final IntRange getOffsetRange(String string) {
            int i = 0;
            if (StringsKt.startsWith$default(string, TypedValues.CycleType.S_WAVE_OFFSET, false, 2, (Object) null)) {
                String str = string;
                int i2 = 0;
                Integer num = null;
                Integer num2 = null;
                while (true) {
                    if (i >= str.length()) {
                        break;
                    }
                    char charAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (Character.isDigit(charAt) || num != null) {
                        if (Character.isDigit(charAt)) {
                            if (num == null) {
                                num = Integer.valueOf(i2);
                            }
                            num2 = Integer.valueOf(i2);
                        } else if (num != null && num2 != null) {
                            return new IntRange(num.intValue(), num2.intValue());
                        }
                    }
                    i++;
                    i2 = i3;
                }
            }
            return null;
        }

        private final ICUToken parse(String string) {
            String str = string;
            Object obj = null;
            if (!StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COMMA, false, 2, (Object) null)) {
                return new ICUPlaceholder(StringsKt.trim((CharSequence) str).toString());
            }
            String obj2 = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(string, AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null)).toString();
            String obj3 = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter$default(string, AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null), AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null)).toString();
            String obj4 = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(StringsKt.substringAfter$default(string, AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null), AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null)).toString();
            switch (obj3.hashCode()) {
                case -1034364087:
                    if (obj3.equals("number")) {
                        ICUNumberFormat[] values = ICUNumberFormat.values();
                        int length = values.length;
                        while (true) {
                            if (r2 < length) {
                                ICUNumberFormat iCUNumberFormat = values[r2];
                                ICUNumberFormat iCUNumberFormat2 = iCUNumberFormat;
                                if (obj4 == null || !StringsKt.equals(obj4, iCUNumberFormat2.getKey(), true)) {
                                    r2++;
                                } else {
                                    obj = iCUNumberFormat;
                                }
                            }
                        }
                        ICUNumberFormat iCUNumberFormat3 = (ICUNumberFormat) ((Enum) obj);
                        if (iCUNumberFormat3 == null) {
                            iCUNumberFormat3 = ICUNumberFormat.Default;
                        }
                        return new ICUNumber(obj2, iCUNumberFormat3);
                    }
                    break;
                case -985163900:
                    if (obj3.equals("plural")) {
                        IntRange offsetRange = getOffsetRange(obj4);
                        int parseInt = offsetRange == null ? 0 : Integer.parseInt(StringsKt.substring(obj4, offsetRange));
                        List<Pair<ICUPluralCategory, List<ICUToken>>> parsePluralOptions = parsePluralOptions(StringsKt.substring(obj4, new IntRange(offsetRange != null ? offsetRange.getLast() + 1 : 0, StringsKt.getLastIndex(obj4))), 10, 100);
                        Iterator<T> it = parsePluralOptions.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (((Pair) next).getFirst() instanceof ICUPluralCategory.Other) {
                                    obj = next;
                                }
                            }
                        }
                        Pair pair = (Pair) obj;
                        if (pair == null) {
                            pair = TuplesKt.to(new ICUPluralCategory.Other(), CollectionsKt.listOf(new ICUText("")));
                        }
                        parsePluralOptions.remove(pair);
                        return new ICUPlural(obj2, parsePluralOptions, (List) pair.getSecond(), parseInt);
                    }
                    break;
                case -906021636:
                    if (obj3.equals("select")) {
                        List<Pair<String, List<ICUToken>>> parseSelectOptions = parseSelectOptions(obj4);
                        Iterator<T> it2 = parseSelectOptions.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (Intrinsics.areEqual(((Pair) next2).getFirst(), Request.JsonKeys.OTHER)) {
                                    obj = next2;
                                }
                            }
                        }
                        Pair pair2 = (Pair) obj;
                        if (pair2 == null) {
                            pair2 = TuplesKt.to(Request.JsonKeys.OTHER, CollectionsKt.listOf(new ICUText("")));
                        }
                        parseSelectOptions.remove(pair2);
                        return new ICUSelect(obj2, parseSelectOptions, (List) pair2.getSecond());
                    }
                    break;
                case 3076014:
                    if (obj3.equals(StringLookupFactory.KEY_DATE)) {
                        ICUDateFormat[] values2 = ICUDateFormat.values();
                        int length2 = values2.length;
                        while (true) {
                            if (r2 < length2) {
                                ICUDateFormat iCUDateFormat = values2[r2];
                                ICUDateFormat iCUDateFormat2 = iCUDateFormat;
                                if (obj4 == null || !StringsKt.equals(obj4, iCUDateFormat2.getKey(), true)) {
                                    r2++;
                                } else {
                                    obj = iCUDateFormat;
                                }
                            }
                        }
                        ICUDateFormat iCUDateFormat3 = (ICUDateFormat) ((Enum) obj);
                        if (iCUDateFormat3 == null) {
                            iCUDateFormat3 = ICUDateFormat.Default;
                        }
                        return new ICUDate(obj2, iCUDateFormat3);
                    }
                    break;
                case 3560141:
                    if (obj3.equals("time")) {
                        ICUDateFormat[] values3 = ICUDateFormat.values();
                        int length3 = values3.length;
                        while (true) {
                            if (r2 < length3) {
                                ICUDateFormat iCUDateFormat4 = values3[r2];
                                ICUDateFormat iCUDateFormat5 = iCUDateFormat4;
                                if (obj4 == null || !StringsKt.equals(obj4, iCUDateFormat5.getKey(), true)) {
                                    r2++;
                                } else {
                                    obj = iCUDateFormat4;
                                }
                            }
                        }
                        ICUDateFormat iCUDateFormat6 = (ICUDateFormat) ((Enum) obj);
                        if (iCUDateFormat6 == null) {
                            iCUDateFormat6 = ICUDateFormat.Default;
                        }
                        return new ICUTime(obj2, iCUDateFormat6);
                    }
                    break;
                case 2146775541:
                    if (obj3.equals("selectordinal")) {
                        IntRange offsetRange2 = getOffsetRange(obj4);
                        int parseInt2 = offsetRange2 == null ? 0 : Integer.parseInt(StringsKt.substring(obj4, offsetRange2));
                        List<Pair<ICUPluralCategory, List<ICUToken>>> parsePluralOptions2 = parsePluralOptions(StringsKt.substring(obj4, new IntRange(offsetRange2 != null ? offsetRange2.getLast() + 1 : 0, StringsKt.getLastIndex(obj4))), 3, 4);
                        Iterator<T> it3 = parsePluralOptions2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object next3 = it3.next();
                                if (((Pair) next3).getFirst() instanceof ICUPluralCategory.Other) {
                                    obj = next3;
                                }
                            }
                        }
                        Pair pair3 = (Pair) obj;
                        if (pair3 == null) {
                            pair3 = TuplesKt.to(new ICUPluralCategory.Other(), CollectionsKt.listOf(new ICUText("")));
                        }
                        parsePluralOptions2.remove(pair3);
                        return new ICUSelectOrdinal(obj2, parsePluralOptions2, (List) pair3.getSecond(), parseInt2);
                    }
                    break;
            }
            return new ICUUnknown(string);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ List tokenize$default(Companion companion, String str, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                list = new ArrayList();
            }
            return companion.tokenize(str, list);
        }

        private final List<ICUToken> tokenize(String string, List<ICUToken> tokens) {
            String str = string;
            if (str.length() == 0) {
                return tokens;
            }
            int lastIndex = StringsKt.getLastIndex(str);
            int i = 0;
            if (lastIndex >= 0) {
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (string.charAt(i) == '{') {
                        if (i2 == i3) {
                            tokens.add(new ICUText(StringsKt.substring(string, RangesKt.until(i4, i))));
                            i4 = i + 1;
                        }
                        i2++;
                    }
                    if (string.charAt(i) == '}' && i2 == (i3 = i3 + 1)) {
                        tokens.add(parse(StringsKt.substring(string, RangesKt.until(i4, i))));
                        i4 = i + 1;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
                i = i4;
            }
            if (i <= StringsKt.getLastIndex(str)) {
                tokens.add(new ICUText(StringsKt.substring(string, new IntRange(i, StringsKt.getLastIndex(str)))));
            }
            return tokens;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String format$default(Companion companion, String str, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                list = null;
            }
            return companion.format(str, (List<? extends Pair<String, ? extends Object>>) list);
        }

        public final String format(String string, List<? extends Pair<String, ? extends Object>> params) {
            List<? extends Pair<String, ? extends Object>> list;
            if (string == null || (list = params) == null || list.isEmpty()) {
                return string;
            }
            List list2 = tokenize$default(this, string, null, 2, null);
            StringBuilder sb = new StringBuilder();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                sb.append(((ICUToken) it.next()).evaluate(params));
            }
            return sb.toString();
        }

        public final String format(String string, MfSParam[] params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ArrayList arrayList = new ArrayList(params.length);
            for (MfSParam mfSParam : params) {
                arrayList.add(TuplesKt.to(mfSParam.key(true), mfSParam.value()));
            }
            return format(string, arrayList);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUNumberFormat;", "Lcom/moneyfarm/i18n/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "Percent", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUNumberFormat implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ICUNumberFormat[] $VALUES;
        public static final ICUNumberFormat Default = new ICUNumberFormat(Profile.DEFAULT_PROFILE_NAME, 0, "");
        public static final ICUNumberFormat Percent = new ICUNumberFormat("Percent", 1, ProfileMeasurement.UNIT_PERCENT);
        private final String key;

        private static final /* synthetic */ ICUNumberFormat[] $values() {
            return new ICUNumberFormat[]{Default, Percent};
        }

        public static EnumEntries<ICUNumberFormat> getEntries() {
            return $ENTRIES;
        }

        public static ICUNumberFormat valueOf(String str) {
            return (ICUNumberFormat) Enum.valueOf(ICUNumberFormat.class, str);
        }

        public static ICUNumberFormat[] values() {
            return (ICUNumberFormat[]) $VALUES.clone();
        }

        private ICUNumberFormat(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.i18n.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ICUNumberFormat[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;", "Lcom/moneyfarm/i18n/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "Short", "Medium", "Long", "Full", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUDateFormat implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ICUDateFormat[] $VALUES;
        private final String key;
        public static final ICUDateFormat Default = new ICUDateFormat(Profile.DEFAULT_PROFILE_NAME, 0, "");
        public static final ICUDateFormat Short = new ICUDateFormat("Short", 1, "short");
        public static final ICUDateFormat Medium = new ICUDateFormat("Medium", 2, "medium");
        public static final ICUDateFormat Long = new ICUDateFormat("Long", 3, Constants.LONG);
        public static final ICUDateFormat Full = new ICUDateFormat("Full", 4, IdentityInteractor.FULL_SDK_VERSION_SUFFIX);

        private static final /* synthetic */ ICUDateFormat[] $values() {
            return new ICUDateFormat[]{Default, Short, Medium, Long, Full};
        }

        public static EnumEntries<ICUDateFormat> getEntries() {
            return $ENTRIES;
        }

        public static ICUDateFormat valueOf(String str) {
            return (ICUDateFormat) Enum.valueOf(ICUDateFormat.class, str);
        }

        public static ICUDateFormat[] values() {
            return (ICUDateFormat[]) $VALUES.clone();
        }

        private ICUDateFormat(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.i18n.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ICUDateFormat[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b&\u0018\u0000 \f2\u00020\u0001:\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "", "key", "", "value", "", "<init>", "(Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getValue", "()I", "Companion", "Zero", "One", "Two", "Few", "Many", "Other", "Value", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class ICUPluralCategory {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String key;
        private final int value;

        public ICUPluralCategory(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.value = i;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getValue() {
            return this.value;
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "key", "", "few", "", "many", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ICUPluralCategory get(String key, int few, int many) {
                Intrinsics.checkNotNullParameter(key, "key");
                switch (key.hashCode()) {
                    case 101272:
                        if (key.equals("few")) {
                            return new Few(few);
                        }
                        break;
                    case 110182:
                        if (key.equals("one")) {
                            return new One();
                        }
                        break;
                    case 115276:
                        if (key.equals("two")) {
                            return new Two();
                        }
                        break;
                    case 3343967:
                        if (key.equals("many")) {
                            return new Many(many);
                        }
                        break;
                    case 3735208:
                        if (key.equals("zero")) {
                            return new Zero();
                        }
                        break;
                    case 106069776:
                        if (key.equals(Request.JsonKeys.OTHER)) {
                            return new Other();
                        }
                        break;
                }
                if (!StringsKt.startsWith$default(key, "=", false, 2, (Object) null)) {
                    return new Other();
                }
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringAfter$default(key, "=", (String) null, 2, (Object) null));
                return intOrNull == null ? new Other() : new Value(intOrNull.intValue());
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Zero;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "<init>", "()V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Zero extends ICUPluralCategory {
            public Zero() {
                super("zero", 0);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$One;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "<init>", "()V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class One extends ICUPluralCategory {
            public One() {
                super("one", 1);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Two;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "<init>", "()V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Two extends ICUPluralCategory {
            public Two() {
                super("two", 2);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Few;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "value", "", "<init>", "(I)V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Few extends ICUPluralCategory {
            public Few(int i) {
                super("few", i);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Many;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "value", "", "<init>", "(I)V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Many extends ICUPluralCategory {
            public Many(int i) {
                super("many", i);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Other;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "<init>", "()V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Other extends ICUPluralCategory {
            public Other() {
                super(Request.JsonKeys.OTHER, -1);
            }
        }

        /* compiled from: MfStringICU.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory$Value;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "value", "", "<init>", "(I)V", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Value extends ICUPluralCategory {
            public Value(int i) {
                super("=", i);
            }
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u001a\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\nH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class ICUToken {
        private final String value;

        public abstract String evaluate(List<? extends Pair<String, ? extends Object>> params);

        public ICUToken(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUUnknown;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "<init>", "(Ljava/lang/String;)V", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUUnknown extends ICUToken {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUUnknown(String value) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUText;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "<init>", "(Ljava/lang/String;)V", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUText extends ICUToken {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUText(String value) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPlaceholder;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "<init>", "(Ljava/lang/String;)V", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUPlaceholder extends ICUToken {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUPlaceholder(String value) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Object second;
            String obj2;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Pair) obj).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null && (second = pair.getSecond()) != null && (obj2 = second.toString()) != null) {
                    return obj2;
                }
            }
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUNumber;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "format", "Lcom/moneyfarm/i18n/MfStringICU$ICUNumberFormat;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/i18n/MfStringICU$ICUNumberFormat;)V", "getFormat", "()Lcom/moneyfarm/i18n/MfStringICU$ICUNumberFormat;", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUNumber extends ICUToken {
        private final ICUNumberFormat format;

        /* compiled from: MfStringICU.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ICUNumberFormat.values().length];
                try {
                    iArr[ICUNumberFormat.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ICUNumberFormat.Percent.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUNumber(String value, ICUNumberFormat format) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
        }

        public final ICUNumberFormat getFormat() {
            return this.format;
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Object second;
            String obj2;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Pair) obj).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null && (second = pair.getSecond()) != null && (obj2 = second.toString()) != null) {
                    Double doubleOrNull = StringsKt.toDoubleOrNull(obj2);
                    if (doubleOrNull == null) {
                        return getValue();
                    }
                    double doubleValue = doubleOrNull.doubleValue();
                    int i = WhenMappings.$EnumSwitchMapping$0[this.format.ordinal()];
                    if (i == 1) {
                        return obj2;
                    }
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(doubleValue);
                }
            }
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUDate;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "format", "Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;)V", "getFormat", "()Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUDate extends ICUToken {
        private final ICUDateFormat format;

        /* compiled from: MfStringICU.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ICUDateFormat.values().length];
                try {
                    iArr[ICUDateFormat.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ICUDateFormat.Short.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ICUDateFormat.Medium.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ICUDateFormat.Long.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ICUDateFormat.Full.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUDate(String value, ICUDateFormat format) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
        }

        public final ICUDateFormat getFormat() {
            return this.format;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Date date;
            String formatDateMedium;
            Object obj2;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((Pair) obj2).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj2;
                if (pair != null) {
                    obj = pair.getSecond();
                    date = obj instanceof Date ? (Date) obj : null;
                    if (date != null) {
                        return getValue();
                    }
                    int i = WhenMappings.$EnumSwitchMapping$0[this.format.ordinal()];
                    if (i == 1) {
                        formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(date);
                    } else if (i == 2) {
                        formatDateMedium = MfStringUtils.INSTANCE.formatDateShort(date);
                    } else if (i == 3) {
                        formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(date);
                    } else if (i == 4) {
                        formatDateMedium = MfStringUtils.INSTANCE.formatDateLong(date);
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        formatDateMedium = MfStringUtils.INSTANCE.formatDateFull(date);
                    }
                    return formatDateMedium == null ? getValue() : formatDateMedium;
                }
            }
            obj = null;
            if (obj instanceof Date) {
            }
            if (date != null) {
            }
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUTime;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", "format", "Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;)V", "getFormat", "()Lcom/moneyfarm/i18n/MfStringICU$ICUDateFormat;", "evaluate", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUTime extends ICUToken {
        private final ICUDateFormat format;

        /* compiled from: MfStringICU.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ICUDateFormat.values().length];
                try {
                    iArr[ICUDateFormat.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ICUDateFormat.Short.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ICUDateFormat.Medium.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ICUDateFormat.Long.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ICUDateFormat.Full.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ICUTime(String value, ICUDateFormat format) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
        }

        public final ICUDateFormat getFormat() {
            return this.format;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Date date;
            String formatTimeMedium;
            Object obj2;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((Pair) obj2).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj2;
                if (pair != null) {
                    obj = pair.getSecond();
                    date = obj instanceof Date ? (Date) obj : null;
                    if (date != null) {
                        return getValue();
                    }
                    int i = WhenMappings.$EnumSwitchMapping$0[this.format.ordinal()];
                    if (i == 1) {
                        formatTimeMedium = MfStringUtils.INSTANCE.formatTimeMedium(date);
                    } else if (i == 2) {
                        formatTimeMedium = MfStringUtils.INSTANCE.formatTimeShort(date);
                    } else if (i == 3) {
                        formatTimeMedium = MfStringUtils.INSTANCE.formatTimeMedium(date);
                    } else if (i == 4) {
                        formatTimeMedium = MfStringUtils.INSTANCE.formatTimeLong(date);
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        formatTimeMedium = MfStringUtils.INSTANCE.formatTimeFull(date);
                    }
                    return formatTimeMedium == null ? getValue() : formatTimeMedium;
                }
            }
            obj = null;
            if (obj instanceof Date) {
            }
            if (date != null) {
            }
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0006\u0018\u00010\u0005H\u0016R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUSelect;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", RRWebOptionsEvent.EVENT_TAG, "", "Lkotlin/Pair;", "fallback", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "evaluate", Message.JsonKeys.PARAMS, "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUSelect extends ICUToken {
        private final List<ICUToken> fallback;
        private final List<Pair<String, List<ICUToken>>> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ICUSelect(String value, List<? extends Pair<String, ? extends List<? extends ICUToken>>> options, List<? extends ICUToken> fallback) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            this.options = options;
            this.fallback = fallback;
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Object obj2;
            List<ICUToken> list;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((Pair) obj2).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj2;
                if (pair != null) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<T> it2 = this.options.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((Pair) next).getFirst(), pair.getSecond())) {
                            obj = next;
                            break;
                        }
                    }
                    Pair pair2 = (Pair) obj;
                    if (pair2 == null || (list = (List) pair2.getSecond()) == null) {
                        list = this.fallback;
                    }
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        sb.append(((ICUToken) it3.next()).evaluate(params));
                    }
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    return sb2;
                }
            }
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00032\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0006\u0018\u00010\u0005H\u0016R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUPlural;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", RRWebOptionsEvent.EVENT_TAG, "", "Lkotlin/Pair;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "fallback", TypedValues.CycleType.S_WAVE_OFFSET, "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "evaluate", Message.JsonKeys.PARAMS, "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUPlural extends ICUToken {
        private final List<ICUToken> fallback;
        private final int offset;
        private final List<Pair<ICUPluralCategory, List<ICUToken>>> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ICUPlural(String value, List<? extends Pair<? extends ICUPluralCategory, ? extends List<? extends ICUToken>>> options, List<? extends ICUToken> fallback, int i) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            this.options = options;
            this.fallback = fallback;
            this.offset = i;
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Object obj2;
            List<ICUToken> list;
            Object valueOf;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((Pair) obj2).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj2;
                if (pair != null) {
                    String obj3 = pair.getSecond().toString();
                    Number intOrNull = StringsKt.toIntOrNull(obj3);
                    if (intOrNull == null) {
                        intOrNull = StringsKt.toDoubleOrNull(obj3);
                    }
                    Number number = intOrNull;
                    if (number == null) {
                        return getValue();
                    }
                    StringBuilder sb = new StringBuilder();
                    Iterator<T> it2 = this.options.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((ICUPluralCategory) ((Pair) next).getFirst()).getValue() == number.doubleValue()) {
                            obj = next;
                            break;
                        }
                    }
                    Pair pair2 = (Pair) obj;
                    if (pair2 == null || (list = (List) pair2.getSecond()) == null) {
                        list = this.fallback;
                    }
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        String evaluate = ((ICUToken) it3.next()).evaluate(params);
                        if (number instanceof Integer) {
                            valueOf = Integer.valueOf(number.intValue() - this.offset);
                        } else {
                            valueOf = number instanceof Double ? Double.valueOf(number.doubleValue() - this.offset) : Integer.valueOf(number.intValue() - this.offset);
                        }
                        sb.append(StringsKt.replace$default(evaluate, "#", valueOf.toString(), false, 4, (Object) null));
                    }
                    return sb.toString();
                }
            }
            return getValue();
        }
    }

    /* compiled from: MfStringICU.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00032\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0006\u0018\u00010\u0005H\u0016R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/i18n/MfStringICU$ICUSelectOrdinal;", "Lcom/moneyfarm/i18n/MfStringICU$ICUToken;", "value", "", RRWebOptionsEvent.EVENT_TAG, "", "Lkotlin/Pair;", "Lcom/moneyfarm/i18n/MfStringICU$ICUPluralCategory;", "fallback", TypedValues.CycleType.S_WAVE_OFFSET, "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "evaluate", Message.JsonKeys.PARAMS, "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ICUSelectOrdinal extends ICUToken {
        private final List<ICUToken> fallback;
        private final int offset;
        private final List<Pair<ICUPluralCategory, List<ICUToken>>> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ICUSelectOrdinal(String value, List<? extends Pair<? extends ICUPluralCategory, ? extends List<? extends ICUToken>>> options, List<? extends ICUToken> fallback, int i) {
            super(value);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            this.options = options;
            this.fallback = fallback;
            this.offset = i;
        }

        @Override // com.moneyfarm.i18n.MfStringICU.ICUToken
        public String evaluate(List<? extends Pair<String, ? extends Object>> params) {
            Object obj;
            Object obj2;
            List<ICUToken> list;
            if (params != null) {
                Iterator<T> it = params.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((Pair) obj2).getFirst(), getValue())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj2;
                if (pair != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(pair.getSecond().toString());
                    if (intOrNull == null) {
                        return getValue();
                    }
                    int intValue = intOrNull.intValue();
                    StringBuilder sb = new StringBuilder();
                    for (Object obj3 : this.options) {
                        Pair pair2 = (Pair) obj3;
                        if ((((ICUPluralCategory) pair2.getFirst()).getValue() == 1 && intValue % 10 == 1 && intValue % 100 != 11) || ((((ICUPluralCategory) pair2.getFirst()).getValue() == 2 && intValue % 10 == 2 && intValue % 100 != 12) || (((ICUPluralCategory) pair2.getFirst()).getValue() == 3 && intValue % 10 == 3 && intValue % 100 != 13))) {
                            obj = obj3;
                            break;
                        }
                    }
                    Pair pair3 = (Pair) obj;
                    if (pair3 == null || (list = (List) pair3.getSecond()) == null) {
                        list = this.fallback;
                    }
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        sb.append(StringsKt.replace$default(((ICUToken) it2.next()).evaluate(params), "#", String.valueOf(intValue - this.offset), false, 4, (Object) null));
                    }
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    return sb2;
                }
            }
            return getValue();
        }
    }
}
