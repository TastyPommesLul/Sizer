package dev.tastypommeslul.sizer.command.argument;
//? if >=26.4 {
//import com.mojang.brigadier.StringReader;
//import com.mojang.brigadier.exceptions.CommandSyntaxException;
//import com.mojang.serialization.Codec;
//import net.minecraft.commands.arguments.SerializableArgument;
//import net.minecraft.commands.arguments.StringRepresentableArgument;
//import net.minecraft.util.StringRepresentable;
//import org.jspecify.annotations.NonNull;
//
//public class ToggleOptionsType_26_4 extends StringRepresentableArgument<ToggleOptions> {
//    private static final ToggleOptionsType_26_4 INSTANCE = new ToggleOptionsType_26_4();
//    public static final SerializableArgument.Type<ToggleOptionsType_26_4> TYPE =
//            SerializableArgument.singletonType(INSTANCE);
//    public static final Codec<ToggleOptions> CODEC = StringRepresentable.fromValues(ToggleOptions::values);
//
//    public ToggleOptionsType_26_4() {
//        super(CODEC, ToggleOptions::values);
//    }
//
//    @Override
//    public @NonNull Type<? extends StringRepresentableArgument<ToggleOptions>> type() {
//        return TYPE;
//    }
//
//    @Override
//    public @NonNull ToggleOptions parse(StringReader reader) throws CommandSyntaxException {
//        return switch (reader.readString()) {
//            case "enabled" -> ToggleOptions.ENABLED;
//            case "useDifferentValues", "use_different_values" -> ToggleOptions.USE_DIFFERENT_VALUES;
//            case "aprilfools", "april_fools" -> ToggleOptions.APRIL_FOOLS;
//            case "everyone" -> ToggleOptions.EVERYONE;
//            default -> throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(reader);
//        };
//    }
//}
//?}