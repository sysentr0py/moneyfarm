package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.InfoBoxSection;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMInformationBox.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMInformationBox;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "isCollapsable", "", "()Z", "sections", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/InfoBoxSection;", "getSections", "()Ljava/util/List;", "sections$delegate", "Lkotlin/Lazy;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMInformationBox extends VMComponent {
    public static final int $stable = 8;
    private final boolean isCollapsable;

    /* renamed from: sections$delegate, reason: from kotlin metadata */
    private final Lazy sections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMInformationBox(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Object param = getParam("collapsable");
        Boolean bool = param instanceof Boolean ? (Boolean) param : null;
        this.isCollapsable = bool != null ? bool.booleanValue() : false;
        this.sections = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMInformationBox$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List sections_delegate$lambda$0;
                sections_delegate$lambda$0 = VMInformationBox.sections_delegate$lambda$0(VMInformationBox.this);
                return sections_delegate$lambda$0;
            }
        });
    }

    /* renamed from: isCollapsable, reason: from getter */
    public final boolean getIsCollapsable() {
        return this.isCollapsable;
    }

    public final List<InfoBoxSection> getSections() {
        return (List) this.sections.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sections_delegate$lambda$0(VMInformationBox vMInformationBox) {
        String str;
        Object m22924constructorimpl;
        Object m22924constructorimpl2;
        Object param = vMInformationBox.getParam("sections");
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        if (param == null || (str = Reflection.getOrCreateKotlinClass(param.getClass()).getSimpleName()) == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        String str2 = str;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), param));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(param);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        String str3 = (String) m22924constructorimpl;
        if (str3.length() > 0) {
            try {
                SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
                Type type = new TypeToken<List<? extends InfoBoxSection>>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMInformationBox$sections_delegate$lambda$0$$inlined$deserializeWithFallback$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                    kotlinxJson2.getSerializersModule();
                    m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(InfoBoxSection.INSTANCE.serializer())), str3));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
                if (m22927exceptionOrNullimpl2 != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str3, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
                    m22924constructorimpl2 = fromJson;
                }
                List list = (List) m22924constructorimpl2;
                return list == null ? CollectionsKt.emptyList() : list;
            } catch (Exception unused) {
                return CollectionsKt.emptyList();
            }
        }
        return CollectionsKt.emptyList();
    }
}
