package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.moneyfarm.R;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.onfido.android.sdk.capture.ui.camera.face.stepbuilder.FaceCaptureStepBuilder;
import com.onfido.android.sdk.capture.ui.options.FlowStep;
import com.onfido.android.sdk.capture.ui.options.stepbuilder.DocumentCaptureStepBuilder;
import com.onfido.android.sdk.capture.ui.options.stepbuilder.document.DrivingLicenceCaptureStepBuilder;
import com.onfido.android.sdk.capture.ui.options.stepbuilder.document.NationalIdentityCaptureStepBuilder;
import com.onfido.android.sdk.capture.utils.CountryCode;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMOnfidoKyc.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0006()*+,-B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0018\u00010\u0019H\u0007J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J \u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019J\b\u0010\"\u001a\u0004\u0018\u00010\u0017J\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020!¢\u0006\u0002\u0010'¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getStatus", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$Status;", "setStatus", "status", "setFaceVariant", "variant", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$FaceVariant;", "getSteps", "", "", "", "hasStep", "type", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$StepType;", "getOptions", "getDocuments", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentData;", "getFaceVariant", "getCustomFlow", "", "Lcom/onfido/android/sdk/capture/ui/options/FlowStep;", "documentData", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentData;)[Lcom/onfido/android/sdk/capture/ui/options/FlowStep;", "Status", "StepType", "DocumentType", "DocumentFormat", "FaceVariant", "DocumentData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMOnfidoKyc extends VMComponent {
    public static final int $stable = 8;

    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[DocumentFormat.values().length];
            try {
                iArr[DocumentFormat.Card.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DocumentFormat.Folded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DocumentType.values().length];
            try {
                iArr2[DocumentType.DrivingLicence.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DocumentType.IdentityCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DocumentType.Passport.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DocumentType.Visa.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[FaceVariant.values().length];
            try {
                iArr3[FaceVariant.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[FaceVariant.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[FaceVariant.Motion.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMOnfidoKyc(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "Success", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Default = new Status(Profile.DEFAULT_PROFILE_NAME, 0, "default");
        public static final Status Success = new Status("Success", 1, "success");
        private final String key;

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Default, Success};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$StepType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Welcome", "Document", "Face", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class StepType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StepType[] $VALUES;
        private final String key;
        public static final StepType Welcome = new StepType("Welcome", 0, "welcome");
        public static final StepType Document = new StepType("Document", 1, "document");
        public static final StepType Face = new StepType("Face", 2, OptionalModuleUtils.FACE);

        private static final /* synthetic */ StepType[] $values() {
            return new StepType[]{Welcome, Document, Face};
        }

        public static EnumEntries<StepType> getEntries() {
            return $ENTRIES;
        }

        public static StepType valueOf(String str) {
            return (StepType) Enum.valueOf(StepType.class, str);
        }

        public static StepType[] values() {
            return (StepType[]) $VALUES.clone();
        }

        private StepType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            StepType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DrivingLicence", "IdentityCard", "Passport", "Visa", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DocumentType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DocumentType[] $VALUES;
        public static final DocumentType DrivingLicence = new DocumentType("DrivingLicence", 0, "driving-license");
        public static final DocumentType IdentityCard = new DocumentType("IdentityCard", 1, "identity-card");
        public static final DocumentType Passport = new DocumentType("Passport", 2, "passport");
        public static final DocumentType Visa = new DocumentType("Visa", 3, "visa");
        private final String key;

        private static final /* synthetic */ DocumentType[] $values() {
            return new DocumentType[]{DrivingLicence, IdentityCard, Passport, Visa};
        }

        public static EnumEntries<DocumentType> getEntries() {
            return $ENTRIES;
        }

        public static DocumentType valueOf(String str) {
            return (DocumentType) Enum.valueOf(DocumentType.class, str);
        }

        public static DocumentType[] values() {
            return (DocumentType[]) $VALUES.clone();
        }

        private DocumentType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            DocumentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentFormat;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Card", "Folded", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DocumentFormat implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DocumentFormat[] $VALUES;
        public static final DocumentFormat Card = new DocumentFormat("Card", 0, "card");
        public static final DocumentFormat Folded = new DocumentFormat("Folded", 1, "folded");
        private final String key;

        private static final /* synthetic */ DocumentFormat[] $values() {
            return new DocumentFormat[]{Card, Folded};
        }

        public static EnumEntries<DocumentFormat> getEntries() {
            return $ENTRIES;
        }

        public static DocumentFormat valueOf(String str) {
            return (DocumentFormat) Enum.valueOf(DocumentFormat.class, str);
        }

        public static DocumentFormat[] values() {
            return (DocumentFormat[]) $VALUES.clone();
        }

        private DocumentFormat(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            DocumentFormat[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$FaceVariant;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Photo", "Video", TypedValues.MotionType.NAME, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class FaceVariant implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FaceVariant[] $VALUES;
        private final String key;
        public static final FaceVariant Photo = new FaceVariant("Photo", 0, "photo");
        public static final FaceVariant Video = new FaceVariant("Video", 1, "video");
        public static final FaceVariant Motion = new FaceVariant(TypedValues.MotionType.NAME, 2, "motion");

        private static final /* synthetic */ FaceVariant[] $values() {
            return new FaceVariant[]{Photo, Video, Motion};
        }

        public static EnumEntries<FaceVariant> getEntries() {
            return $ENTRIES;
        }

        public static FaceVariant valueOf(String str) {
            return (FaceVariant) Enum.valueOf(FaceVariant.class, str);
        }

        public static FaceVariant[] values() {
            return (FaceVariant[]) $VALUES.clone();
        }

        private FaceVariant(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            FaceVariant[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: VMOnfidoKyc.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J:\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentData;", "", "type", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentType;", "format", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentFormat;", "icon", "", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentType;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentFormat;ILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getType", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentType;", "getFormat", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentFormat;", "getIcon", "()I", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "component1", "component2", "component3", "component4", "component4-JxLJQgU", "copy", "copy-yG4cIWI", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentType;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentFormat;ILjava/lang/String;)Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class DocumentData {
        public static final int $stable = 0;
        private final DocumentFormat format;
        private final int icon;
        private final String label;
        private final DocumentType type;

        public /* synthetic */ DocumentData(DocumentType documentType, DocumentFormat documentFormat, int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(documentType, documentFormat, i, str);
        }

        /* renamed from: copy-yG4cIWI$default, reason: not valid java name */
        public static /* synthetic */ DocumentData m21195copyyG4cIWI$default(DocumentData documentData, DocumentType documentType, DocumentFormat documentFormat, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                documentType = documentData.type;
            }
            if ((i2 & 2) != 0) {
                documentFormat = documentData.format;
            }
            if ((i2 & 4) != 0) {
                i = documentData.icon;
            }
            if ((i2 & 8) != 0) {
                str = documentData.label;
            }
            return documentData.m21197copyyG4cIWI(documentType, documentFormat, i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final DocumentType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final DocumentFormat getFormat() {
            return this.format;
        }

        /* renamed from: component3, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: copy-yG4cIWI, reason: not valid java name */
        public final DocumentData m21197copyyG4cIWI(DocumentType type, DocumentFormat format, int icon, String label) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            return new DocumentData(type, format, icon, label, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DocumentData)) {
                return false;
            }
            DocumentData documentData = (DocumentData) other;
            return this.type == documentData.type && this.format == documentData.format && this.icon == documentData.icon && MfSSmithersKey.m12706equalsimpl0(this.label, documentData.label);
        }

        public int hashCode() {
            int hashCode = this.type.hashCode() * 31;
            DocumentFormat documentFormat = this.format;
            return ((((hashCode + (documentFormat == null ? 0 : documentFormat.hashCode())) * 31) + Integer.hashCode(this.icon)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.label);
        }

        public String toString() {
            return "DocumentData(type=" + this.type + ", format=" + this.format + ", icon=" + this.icon + ", label=" + MfSSmithersKey.m12708toStringimpl(this.label) + ")";
        }

        private DocumentData(DocumentType type, DocumentFormat documentFormat, int i, String label) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            this.type = type;
            this.format = documentFormat;
            this.icon = i;
            this.label = label;
        }

        public final DocumentFormat getFormat() {
            return this.format;
        }

        public final int getIcon() {
            return this.icon;
        }

        /* renamed from: getLabel-JxLJQgU, reason: not valid java name */
        public final String m21198getLabelJxLJQgU() {
            return this.label;
        }

        public final DocumentType getType() {
            return this.type;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMOnfidoKyc vMOnfidoKyc) {
        return vMOnfidoKyc.getStatus() == Status.Success || !vMOnfidoKyc.getComponent().isMandatory();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMOnfidoKyc$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMOnfidoKyc.initValidator$lambda$0(VMOnfidoKyc.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("status"), null);
    }

    public final Status getStatus() {
        Object value = getManager().getValue(getKey("status"));
        Status status = null;
        String str = value instanceof String ? (String) value : null;
        Status[] values = Status.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Status status2 = values[i];
            Status status3 = status2;
            if (str != null && StringsKt.equals(str, status3.getKey(), true)) {
                status = status2;
                break;
            }
            i++;
        }
        Status status4 = status;
        return status4 == null ? Status.Default : status4;
    }

    public final void setStatus(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        getManager().setValue(getKey("status"), status.getKey());
    }

    public final void setFaceVariant(FaceVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        getManager().setValue(getKey("faceIdentificationType"), variant.getKey());
    }

    public final List<Map<String, Object>> getSteps() {
        Object param = getParam("steps");
        if (param instanceof List) {
            return (List) param;
        }
        return null;
    }

    public final boolean hasStep(StepType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<Map<String, Object>> steps = getSteps();
        if (steps != null) {
            List<Map<String, Object>> list = steps;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Map) it.next()).get("type"), type.getKey())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Map<String, Object> getOptions(StepType type) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        List<Map<String, Object>> steps = getSteps();
        if (steps != null) {
            Iterator<T> it = steps.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((Map) obj).get("type"), type.getKey())) {
                    break;
                }
            }
            Map map = (Map) obj;
            if (map != null && (obj2 = map.get(RRWebOptionsEvent.EVENT_TAG)) != null) {
                return isNotAttached.asMapStringAny(obj2);
            }
        }
        return null;
    }

    public final List<DocumentData> getDocuments() {
        DocumentType documentType;
        DocumentFormat documentFormat;
        Map<String, Object> options = getOptions(StepType.Document);
        Object obj = options != null ? options.get("documents") : null;
        List<Map> list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map map : list) {
            Object obj2 = map.get("type");
            String str = obj2 instanceof String ? (String) obj2 : null;
            DocumentType[] values = DocumentType.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    documentType = null;
                    break;
                }
                documentType = values[i];
                DocumentType documentType2 = documentType;
                if (str != null && StringsKt.equals(str, documentType2.getKey(), true)) {
                    break;
                }
                i++;
            }
            DocumentType documentType3 = documentType;
            if (documentType3 != null) {
                Object obj3 = map.get("formats");
                List<String> list2 = obj3 instanceof List ? (List) obj3 : null;
                List list3 = list2;
                if (list3 == null || list3.isEmpty()) {
                    arrayList.add(new DocumentData(documentType3, null, getDocuments$lambda$8$icon$default(documentType3, null, 2, null), getDocuments$lambda$8$label$default(documentType3, null, 2, null), null));
                } else {
                    for (String str2 : list2) {
                        DocumentFormat[] values2 = DocumentFormat.values();
                        int length2 = values2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length2) {
                                documentFormat = null;
                                break;
                            }
                            documentFormat = values2[i2];
                            DocumentFormat documentFormat2 = documentFormat;
                            if (str2 != null && StringsKt.equals(str2, documentFormat2.getKey(), true)) {
                                break;
                            }
                            i2++;
                        }
                        DocumentFormat documentFormat3 = documentFormat;
                        if (documentFormat3 != null) {
                            arrayList.add(new DocumentData(documentType3, documentFormat3, getDocuments$lambda$8$icon(documentType3, documentFormat3), getDocuments$lambda$8$label(documentType3, documentFormat3), null));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static final int getDocuments$lambda$8$icon(DocumentType documentType, DocumentFormat documentFormat) {
        int i = WhenMappings.$EnumSwitchMapping$1[documentType.ordinal()];
        if (i == 1) {
            return R.drawable.ic_doc_driving_licence;
        }
        if (i != 2) {
            if (i == 3) {
                return R.drawable.ic_doc_passport;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return R.drawable.ic_doc_id_paper;
        }
        int i2 = documentFormat == null ? -1 : WhenMappings.$EnumSwitchMapping$0[documentFormat.ordinal()];
        if (i2 == -1) {
            return R.drawable.ic_doc_id_card;
        }
        if (i2 == 1) {
            return R.drawable.ic_doc_id_card;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.ic_doc_id_paper;
    }

    static /* synthetic */ int getDocuments$lambda$8$icon$default(DocumentType documentType, DocumentFormat documentFormat, int i, Object obj) {
        if ((i & 2) != 0) {
            documentFormat = null;
        }
        return getDocuments$lambda$8$icon(documentType, documentFormat);
    }

    private static final String getDocuments$lambda$8$label(DocumentType documentType, DocumentFormat documentFormat) {
        int i = WhenMappings.$EnumSwitchMapping$1[documentType.ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m17707getWizardComponentOnfidoKycDocumentDrivingLicenseJxLJQgU();
        }
        if (i != 2) {
            if (i == 3) {
                return MfSSmithersKey.INSTANCE.m17710getWizardComponentOnfidoKycDocumentPassportJxLJQgU();
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return MfSSmithersKey.INSTANCE.m17711getWizardComponentOnfidoKycDocumentVisaJxLJQgU();
        }
        int i2 = documentFormat == null ? -1 : WhenMappings.$EnumSwitchMapping$0[documentFormat.ordinal()];
        if (i2 == -1) {
            return MfSSmithersKey.INSTANCE.m17708getWizardComponentOnfidoKycDocumentIdentityCardCardJxLJQgU();
        }
        if (i2 == 1) {
            return MfSSmithersKey.INSTANCE.m17708getWizardComponentOnfidoKycDocumentIdentityCardCardJxLJQgU();
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return MfSSmithersKey.INSTANCE.m17709getWizardComponentOnfidoKycDocumentIdentityCardFoldedJxLJQgU();
    }

    static /* synthetic */ String getDocuments$lambda$8$label$default(DocumentType documentType, DocumentFormat documentFormat, int i, Object obj) {
        if ((i & 2) != 0) {
            documentFormat = null;
        }
        return getDocuments$lambda$8$label(documentType, documentFormat);
    }

    public final FaceVariant getFaceVariant() {
        Map<String, Object> options = getOptions(StepType.Face);
        FaceVariant faceVariant = null;
        Object obj = options != null ? options.get("variant") : null;
        String str = obj instanceof String ? (String) obj : null;
        FaceVariant[] values = FaceVariant.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            FaceVariant faceVariant2 = values[i];
            FaceVariant faceVariant3 = faceVariant2;
            if (str != null && StringsKt.equals(str, faceVariant3.getKey(), true)) {
                faceVariant = faceVariant2;
                break;
            }
            i++;
        }
        return faceVariant;
    }

    public final FlowStep[] getCustomFlow(DocumentData documentData) {
        Intrinsics.checkNotNullParameter(documentData, "documentData");
        ArrayList arrayList = new ArrayList();
        if (hasStep(StepType.Welcome)) {
            arrayList.add(FlowStep.WELCOME);
        }
        if (hasStep(StepType.Document)) {
            int i = WhenMappings.$EnumSwitchMapping$1[documentData.getType().ordinal()];
            if (i == 1) {
                DrivingLicenceCaptureStepBuilder forDrivingLicence = DocumentCaptureStepBuilder.forDrivingLicence();
                com.onfido.android.sdk.capture.DocumentFormat customFlow$lambda$14$getFormat = getCustomFlow$lambda$14$getFormat(documentData);
                if (customFlow$lambda$14$getFormat != null) {
                    forDrivingLicence.withDocumentFormat(customFlow$lambda$14$getFormat);
                }
                arrayList.add(forDrivingLicence.build());
            } else if (i == 2) {
                NationalIdentityCaptureStepBuilder forNationalIdentity = DocumentCaptureStepBuilder.forNationalIdentity();
                com.onfido.android.sdk.capture.DocumentFormat customFlow$lambda$14$getFormat2 = getCustomFlow$lambda$14$getFormat(documentData);
                if (customFlow$lambda$14$getFormat2 != null) {
                    forNationalIdentity.withDocumentFormat(customFlow$lambda$14$getFormat2);
                    if (customFlow$lambda$14$getFormat2 == com.onfido.android.sdk.capture.DocumentFormat.FOLDED) {
                        forNationalIdentity.withCountry(CountryCode.IT);
                    }
                }
                arrayList.add(forNationalIdentity.build());
            } else if (i == 3) {
                arrayList.add(DocumentCaptureStepBuilder.forPassport().build());
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList.add(DocumentCaptureStepBuilder.forVisa().build());
            }
        }
        if (hasStep(StepType.Face)) {
            FaceVariant faceVariant = getFaceVariant();
            int i2 = faceVariant == null ? -1 : WhenMappings.$EnumSwitchMapping$2[faceVariant.ordinal()];
            if (i2 != -1) {
                if (i2 == 1) {
                    arrayList.add(FaceCaptureStepBuilder.forPhoto().build());
                } else if (i2 == 2) {
                    arrayList.add(FaceCaptureStepBuilder.forVideo().build());
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList.add(FaceCaptureStepBuilder.forMotion().build());
                }
            }
        }
        return (FlowStep[]) arrayList.toArray(new FlowStep[0]);
    }

    private static final com.onfido.android.sdk.capture.DocumentFormat getCustomFlow$lambda$14$getFormat(DocumentData documentData) {
        DocumentFormat format = documentData.getFormat();
        if (format == null) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
        if (i == 1) {
            return com.onfido.android.sdk.capture.DocumentFormat.CARD;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return com.onfido.android.sdk.capture.DocumentFormat.FOLDED;
    }
}
