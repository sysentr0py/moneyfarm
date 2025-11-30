package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.apache.commons.lang3.time.TimeZones;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: VMDate.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0003J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0011J\u000e\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0011J\u0012\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010#\u001a\u00020$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDate;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "mMinDate", "Ljava/util/Calendar;", "mMaxDate", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "setValue", "value", "", "getValue", "isNotValid", StringLookupFactory.KEY_DATE, "getCaption", "setMinDate", "cal", "setMaxDate", "getErrorCopy", "getPlatform", "Lcom/moneyfarm/data/enum/Platform;", "Error", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMDate extends VMComponent {
    private final Datamanager datamanager;
    private Calendar mMaxDate;
    private Calendar mMinDate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: VMDate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Error.values().length];
            try {
                iArr[Error.BeforeMinDate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Error.AfterMaxDate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Error.NotValid.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMDate(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
    }

    /* compiled from: VMDate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000b\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDate$Error;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLabel-JxLJQgU$app_playStoreRelease", "Ljava/lang/String;", "NotValid", "BeforeMinDate", "AfterMaxDate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Error extends Enum<Error> implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Error[] $VALUES;
        private final String key;
        private final String label;
        public static final Error NotValid = new Error("NotValid", 0, "notValid", MfSSmithersKey.INSTANCE.m17655getWizardComponentDateErrorNotValidJxLJQgU());
        public static final Error BeforeMinDate = new Error("BeforeMinDate", 1, "beforeMinDate", MfSSmithersKey.INSTANCE.m17654getWizardComponentDateErrorBeforeMinDateJxLJQgU());
        public static final Error AfterMaxDate = new Error("AfterMaxDate", 2, "afterMaxDate", MfSSmithersKey.INSTANCE.m17653getWizardComponentDateErrorAfterMaxDateJxLJQgU());

        private static final /* synthetic */ Error[] $values() {
            return new Error[]{NotValid, BeforeMinDate, AfterMaxDate};
        }

        public static EnumEntries<Error> getEntries() {
            return $ENTRIES;
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        private Error(String str, int i, String str2, String str3) {
            super(str, i);
            this.key = str2;
            this.label = str3;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        /* renamed from: getLabel-JxLJQgU$app_playStoreRelease, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        static {
            Error[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: VMDate.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rJ(\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0002J(\u0010\u0012\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDate$Companion;", "", "<init>", "()V", "dateFormat", "", "platform", "Lcom/moneyfarm/data/enum/Platform;", "formatDate", "cal", "Ljava/util/Calendar;", "getDate", "value", "", "getError", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDate$Error;", "minDate", "maxDate", "isValidDate", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {

        /* compiled from: VMDate.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.UK.ordinal()] = 2;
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

        public final String dateFormat(Platform platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                return "GG/MM/AAAA";
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return "DD/MM/YYYY";
        }

        public final String formatDate(Calendar cal) {
            if (cal == null) {
                return null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%02d/%02d/%4d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(5)), Integer.valueOf(cal.get(2) + 1), Integer.valueOf(cal.get(1))}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public static /* synthetic */ boolean isValidDate$default(Companion companion, CharSequence charSequence, Calendar calendar, Calendar calendar2, int i, Object obj) {
            if ((i & 2) != 0) {
                calendar = null;
            }
            if ((i & 4) != 0) {
                calendar2 = null;
            }
            return companion.isValidDate(charSequence, calendar, calendar2);
        }

        public final boolean isValidDate(CharSequence value, Calendar minDate, Calendar maxDate) {
            return getError(value, minDate, maxDate) == null;
        }

        public final Calendar getDate(CharSequence value) {
            Date date;
            Intrinsics.checkNotNullParameter(value, "value");
            int length = value.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (Character.isLetter(value.charAt(i))) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                return null;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TOValueViewModel.DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            simpleDateFormat.setLenient(false);
            try {
                date = simpleDateFormat.parse(value.toString());
            } catch (Exception e) {
                e.printStackTrace();
                date = null;
            }
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Error getError(CharSequence value, Calendar minDate, Calendar maxDate) {
            boolean z;
            if (value != null) {
                int length = value.length();
                boolean z2 = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    if (Character.isLetter(value.charAt(i))) {
                        break;
                    }
                    i++;
                }
                if (i < 0) {
                    Calendar date = getDate(value);
                    if (date == null) {
                        return Error.NotValid;
                    }
                    if (minDate != null) {
                        if (date.compareTo(minDate) < 0) {
                            z = true;
                            if (!z) {
                                return Error.BeforeMinDate;
                            }
                            if (maxDate != null) {
                                if (date.compareTo(maxDate) > 0) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                return Error.AfterMaxDate;
                            }
                            return null;
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
            }
            return Error.NotValid;
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMDate$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMDate.initValidator$lambda$0(VMDate.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    public static final boolean initValidator$lambda$0(VMDate vMDate) {
        return (MfStringUtils.INSTANCE.parseServerDate(vMDate.getValue()) == null && vMDate.getComponent().isMandatory()) ? false : true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey(StringLookupFactory.KEY_DATE), null);
    }

    public final void setValue(CharSequence value) {
        String str;
        WizardManager manager = getManager();
        String key = getKey(StringLookupFactory.KEY_DATE);
        if (value != null) {
            Companion companion = INSTANCE;
            if (companion.isValidDate(value, this.mMinDate, this.mMaxDate)) {
                str = MfStringUtils.INSTANCE.parseServerDate(companion.getDate(value));
                manager.setValue(key, str);
            }
        }
        str = null;
        manager.setValue(key, str);
    }

    public final String getValue() {
        Object value = getManager().getValue(getKey(StringLookupFactory.KEY_DATE));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam(StringLookupFactory.KEY_DATE);
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setValue(str2);
        setParam(StringLookupFactory.KEY_DATE, null);
        return str2;
    }

    public final boolean isNotValid(String r3) {
        Intrinsics.checkNotNullParameter(r3, "date");
        return getValue() == null && r3.length() > 0 && !Intrinsics.areEqual(r3, INSTANCE.dateFormat(this.datamanager.getPlatform()));
    }

    public final String getCaption() {
        Object param = getParam("caption");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final void setMinDate(Calendar cal) {
        Intrinsics.checkNotNullParameter(cal, "cal");
        this.mMinDate = cal;
    }

    public final void setMaxDate(Calendar cal) {
        Intrinsics.checkNotNullParameter(cal, "cal");
        this.mMaxDate = cal;
    }

    public final CharSequence getErrorCopy(CharSequence value) {
        Companion companion = INSTANCE;
        Error error = companion.getError(value, this.mMinDate, this.mMaxDate);
        int i = error == null ? -1 : WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(Error.BeforeMinDate.getLabel(), new MfSParam(MfSParam.Key.Date.INSTANCE, companion.formatDate(this.mMinDate)));
        }
        if (i == 2) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(Error.AfterMaxDate.getLabel(), new MfSParam(MfSParam.Key.Date.INSTANCE, companion.formatDate(this.mMaxDate)));
        }
        if (i != 3) {
            return null;
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(Error.NotValid.getLabel(), new MfSParam[0]);
    }

    public final Platform getPlatform() {
        return this.datamanager.getPlatform();
    }
}
