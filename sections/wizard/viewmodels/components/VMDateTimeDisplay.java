package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.utils.MfTimeUtil;
import defpackage.getReadableAddress;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMDateTimeDisplay.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001:\u0001/B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010.\u001a\u00020\u0003H\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010 \u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0011\u0010\"\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010\u001bR\u0011\u0010$\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b%\u0010\u001bR\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u001bR\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010\u001bR\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010\u001bR\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010\u001b¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDateTimeDisplay;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "getType", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDateTimeDisplay$AppointmentType;", "dateTime", "Ljava/util/Date;", "getDateTime$annotations", "()V", "getDateTime", "()Ljava/util/Date;", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "getTimeZone$annotations", "getTimeZone", "()Ljava/lang/String;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "whenTitle", "getWhenTitle", "whenText", "getWhenText", "howTitle", "getHowTitle", "typePhone", "getTypePhone", "typeVideo", "getTypeVideo", "infoCtaOpen", "getInfoCtaOpen", "infoCtaClose", "getInfoCtaClose", "infoMarkdown", "getInfoMarkdown", "getTime", "AppointmentType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMDateTimeDisplay extends VMComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;

    /* compiled from: VMDateTimeDisplay.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppointmentType.values().length];
            try {
                iArr[AppointmentType.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppointmentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getDateTime$annotations() {
    }

    public static /* synthetic */ void getTimeZone$annotations() {
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMDateTimeDisplay(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMDateTimeDisplay.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDateTimeDisplay$AppointmentType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Phone", "Video", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class AppointmentType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppointmentType[] $VALUES;
        public static final AppointmentType Phone = new AppointmentType("Phone", 0, HintConstants.AUTOFILL_HINT_PHONE);
        public static final AppointmentType Video = new AppointmentType("Video", 1, "video");
        private final String key;

        private static final /* synthetic */ AppointmentType[] $values() {
            return new AppointmentType[]{Phone, Video};
        }

        public static EnumEntries<AppointmentType> getEntries() {
            return $ENTRIES;
        }

        public static AppointmentType valueOf(String str) {
            return (AppointmentType) Enum.valueOf(AppointmentType.class, str);
        }

        public static AppointmentType[] values() {
            return (AppointmentType[]) $VALUES.clone();
        }

        private AppointmentType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            AppointmentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final AppointmentType getType() {
        Object param = getParam("type");
        AppointmentType appointmentType = null;
        String str = param instanceof String ? (String) param : null;
        AppointmentType[] values = AppointmentType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AppointmentType appointmentType2 = values[i];
            AppointmentType appointmentType3 = appointmentType2;
            if (str != null && StringsKt.equals(str, appointmentType3.getKey(), true)) {
                appointmentType = appointmentType2;
                break;
            }
            i++;
        }
        AppointmentType appointmentType4 = appointmentType;
        return appointmentType4 == null ? AppointmentType.Phone : appointmentType4;
    }

    public final Date getDateTime() {
        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
        Object param = getParam("dateTime");
        return mfTimeUtil.getDateWithServerTimeStamp(param instanceof String ? (String) param : null);
    }

    public final String getTimeZone() {
        Object param = getParam(RemoteConfigConstants.RequestFieldKey.TIME_ZONE);
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final String getPhoneNumber() {
        Object param = getParam(HintConstants.AUTOFILL_HINT_PHONE_NUMBER);
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final String getWhenTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17663getWizardComponentDateTimeDisplayWhenJxLJQgU(), new MfSParam[0]);
    }

    public final String getWhenText() {
        return MfStringUtils.INSTANCE.formatDateLong(getDateTime()) + " - " + getTime();
    }

    public final String getHowTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17656getWizardComponentDateTimeDisplayHowJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypePhone() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17661getWizardComponentDateTimeDisplayTypePhoneJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeVideo() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17662getWizardComponentDateTimeDisplayTypeVideoJxLJQgU(), new MfSParam[0]);
    }

    public final String getInfoCtaOpen() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17658getWizardComponentDateTimeDisplayInfoCtaOpenJxLJQgU(), new MfSParam[0]);
    }

    public final String getInfoCtaClose() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17657getWizardComponentDateTimeDisplayInfoCtaCloseJxLJQgU(), new MfSParam[0]);
    }

    public final String getInfoMarkdown() {
        String m17659getWizardComponentDateTimeDisplayInfoPhoneMarkdownJxLJQgU;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            m17659getWizardComponentDateTimeDisplayInfoPhoneMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m17659getWizardComponentDateTimeDisplayInfoPhoneMarkdownJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m17659getWizardComponentDateTimeDisplayInfoPhoneMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m17660getWizardComponentDateTimeDisplayInfoVideoMarkdownJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m17659getWizardComponentDateTimeDisplayInfoPhoneMarkdownJxLJQgU, new MfSParam[0]);
    }

    public final String getTime() {
        Date dateTime = getDateTime();
        if (dateTime == null) {
            return "";
        }
        Platform platform = this.datamanager.getPlatform();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", getReadableAddress.getLocale(platform));
        simpleDateFormat.setTimeZone(getTimeZone() == null ? getReadableAddress.getTimeZone(platform) : TimeZone.getTimeZone(getTimeZone()));
        String format = simpleDateFormat.format(dateTime);
        Intrinsics.checkNotNullExpressionValue(format, "let(...)");
        return format;
    }
}
