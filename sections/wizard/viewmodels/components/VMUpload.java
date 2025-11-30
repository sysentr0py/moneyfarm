package com.moneyfarm.sections.wizard.viewmodels.components;

import android.app.Application;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import defpackage.isNotAttached;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: VMUpload.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010 \u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\b\u0010%\u001a\u0004\u0018\u00010&J\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(J\b\u0010*\u001a\u0004\u0018\u00010\u0005J\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020\u0010J\u000e\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0010J\u0018\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0010J\u000e\u00107\u001a\u00020\u00182\u0006\u00104\u001a\u000205J\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000109J\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(J\u0006\u0010;\u001a\u00020\u0005J\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000109J\u0006\u0010=\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006?"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMUpload;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Landroid/app/Application;Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "_loadingStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "loadingStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "initValidator", "Lkotlin/Function0;", "onClearStorage", "", "getContentType", "setContentType", "contentType", "getWaitingForResult", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMUpload$ResultType;", "setWaitingForResult", "type", "isWaitingForCameraPermission", "setWaitingForCameraPermission", "waiting", "isImage", "isPdf", "sizeLimit", "", "picker", "", "", "pickerMethod", "pickerUrl", "pickerPlaceholder", "Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "pickerTitle", "pickerAlreadyUploaded", "setPickerAlreadyUploaded", "value", "createTempFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "forCameraIntent", "upload", "mimeTypes", "", "description", "descriptionTitle", "descriptionFeatures", "markdownDescription", "ResultType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMUpload extends VMComponent {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _loadingStateFlow;
    private final Application application;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMUpload(Application application, String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.application = application;
        this._loadingStateFlow = StateFlowKt.MutableStateFlow(false);
        setValidator(initValidator());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMUpload.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMUpload$ResultType;", "", "<init>", "(Ljava/lang/String;I)V", "Camera", "Gallery", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ResultType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType Camera = new ResultType("Camera", 0);
        public static final ResultType Gallery = new ResultType("Gallery", 1);

        private static final /* synthetic */ ResultType[] $values() {
            return new ResultType[]{Camera, Gallery};
        }

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ResultType(String str, int i) {
        }
    }

    public final StateFlow<Boolean> getLoadingStateFlow() {
        return FlowKt.asStateFlow(this._loadingStateFlow);
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMUpload$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMUpload.initValidator$lambda$0(VMUpload.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMUpload vMUpload) {
        return !vMUpload.getComponent().isMandatory() || vMUpload.pickerAlreadyUploaded() || isNotAttached.getTempFile(vMUpload.application, vMUpload, false).exists();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("UI_FileType"), null);
        getManager().setValue(getKey("UI_WaitingForResult"), null);
    }

    public final String getContentType() {
        Object value = getManager().getValue(getKey("UI_FileType"));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final void setContentType(String contentType) {
        getManager().setValue(getKey("UI_FileType"), contentType);
    }

    public final ResultType getWaitingForResult() {
        Object value = getManager().getValue(getKey("UI_WaitingForResult"));
        if (value instanceof ResultType) {
            return (ResultType) value;
        }
        return null;
    }

    public final void setWaitingForResult(ResultType type) {
        getManager().setValue(getKey("UI_WaitingForResult"), type);
    }

    public final boolean isWaitingForCameraPermission() {
        return Intrinsics.areEqual(getManager().getValue(getKey("UI_WaitingForCameraPermission")), (Object) true);
    }

    public final void setWaitingForCameraPermission(boolean waiting) {
        getManager().setValue(getKey("UI_WaitingForCameraPermission"), Boolean.valueOf(waiting));
    }

    public final boolean isImage() {
        String contentType = getContentType();
        return contentType != null && StringsKt.startsWith$default(contentType, "image/", false, 2, (Object) null);
    }

    public final boolean isPdf() {
        return Intrinsics.areEqual(getContentType(), "application/pdf");
    }

    public final Number sizeLimit() {
        Object param = getParam("sizeLimit");
        if (param instanceof Number) {
            return (Number) param;
        }
        return null;
    }

    public final Map<String, Object> picker() {
        Object param = getParam("picker");
        if (param instanceof Map) {
            return (Map) param;
        }
        return null;
    }

    public final String pickerMethod() {
        Map<String, Object> picker = picker();
        Object obj = picker != null ? picker.get("method") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String pickerUrl() {
        Map<String, Object> picker = picker();
        Object obj = picker != null ? picker.get("url") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final WizardResourceImage pickerPlaceholder() {
        Map<String, Object> picker = picker();
        Object obj = picker != null ? picker.get("placeholder") : null;
        WizardResourceImage resourceImage = getResourceImage(obj instanceof String ? (String) obj : null);
        return resourceImage == WizardResourceImage.Undefined ? WizardResourceImage.GenericIdentificationDocumentFront : resourceImage;
    }

    public final String pickerTitle() {
        MfS.Companion companion = MfS.INSTANCE;
        Map<String, Object> picker = picker();
        Object obj = picker != null ? picker.get("title") : null;
        return companion.smithers(obj instanceof String ? (String) obj : null, new MfSParam[0]);
    }

    public final boolean pickerAlreadyUploaded() {
        Map<String, Object> picker = picker();
        Object obj = picker != null ? picker.get("alreadyUploaded") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void setPickerAlreadyUploaded(boolean value) {
        Map<String, Object> picker = picker();
        Map mutableMap = picker != null ? MapsKt.toMutableMap(picker) : null;
        if (mutableMap != null) {
            mutableMap.put("alreadyUploaded", Boolean.valueOf(value));
        }
        setParam("picker", mutableMap);
    }

    public final File createTempFile(Context context, boolean forCameraIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File tempFile = isNotAttached.getTempFile(context, this, forCameraIntent);
            if (tempFile.exists()) {
                tempFile.delete();
            }
            tempFile.deleteOnExit();
            return tempFile;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void upload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File tempFile = isNotAttached.getTempFile(this.application, this, false);
        String contentType = getContentType();
        if (((!tempFile.exists() || contentType == null) && pickerAlreadyUploaded()) || this._loadingStateFlow.getValue().booleanValue()) {
            return;
        }
        this._loadingStateFlow.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMUpload$upload$1(contentType, this, context, tempFile, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void upload$handleResult(VMUpload vMUpload, boolean z) {
        VMUpload vMUpload2 = vMUpload;
        isNotAttached.getTempFile(vMUpload.application, vMUpload2, true).delete();
        isNotAttached.getTempFile(vMUpload.application, vMUpload2, false).delete();
        isNotAttached.getTempPDFRenderFile(vMUpload.application, vMUpload2).delete();
        vMUpload.setPickerAlreadyUploaded(z);
        vMUpload._loadingStateFlow.setValue(false);
    }

    public final List<String> mimeTypes() {
        Object param = getParam("mimeTypes");
        if (param instanceof List) {
            return (List) param;
        }
        return null;
    }

    public final Map<String, Object> description() {
        Object param = getParam("description");
        if (param instanceof Map) {
            return (Map) param;
        }
        return null;
    }

    public final String descriptionTitle() {
        MfS.Companion companion = MfS.INSTANCE;
        Map<String, Object> description = description();
        Object obj = description != null ? description.get("title") : null;
        return companion.smithers(obj instanceof String ? (String) obj : null, new MfSParam[0]);
    }

    public final List<String> descriptionFeatures() {
        Map<String, Object> description = description();
        Object obj = description != null ? description.get("features") : null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(MfS.INSTANCE.smithers((String) it.next(), new MfSParam[0]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence markdownDescription$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "- " + it;
    }

    public final String markdownDescription() {
        String str = "#### " + descriptionTitle();
        List<String> descriptionFeatures = descriptionFeatures();
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, descriptionFeatures != null ? CollectionsKt.joinToString$default(descriptionFeatures, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMUpload$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence markdownDescription$lambda$3;
                markdownDescription$lambda$3 = VMUpload.markdownDescription$lambda$3((String) obj);
                return markdownDescription$lambda$3;
            }
        }, 30, null) : null}), StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}
